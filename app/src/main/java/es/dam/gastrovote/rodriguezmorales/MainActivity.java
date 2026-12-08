
package es.dam.gastrovote.rodriguezmorales;

//Ginés Rodríguez Morales 2 DAM
import android.view.Menu;
import android.view.MenuItem;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private TextView tvSaludo;
    private TextView tvProgresoRuta;
    private TextView tvEstadoConexion;
    private ProgressBar pbRuta;

    private Preferencias preferencias;
    private boolean[] baresResenados;
    private ActivityResultLauncher<String> solicitudPermisoNotificaciones;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        preferencias = new Preferencias(this);

        solicitudPermisoNotificaciones = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                concedido -> {
                }
        );

        crearCanalNotificaciones();
        solicitarPermisoNotificaciones();

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvSaludo = findViewById(R.id.tvSaludo);
        tvProgresoRuta = findViewById(R.id.tvProgresoRuta);
        tvEstadoConexion = findViewById(R.id.tvEstadoConexion);
        pbRuta = findViewById(R.id.pbRuta);

        actualizarSaludo();

        int cantidadBares = getResources()
                .getStringArray(R.array.bares).length;

        baresResenados = preferencias.obtenerBaresResenados(cantidadBares);

        actualizarProgresoRuta();
        actualizarConexion();
        //Conexion con ruta
        Button btnVerRuta = findViewById(R.id.btnVerRuta);

        btnVerRuta.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RutaActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (preferencias != null) {

            actualizarSaludo();

            int cantidadBares = getResources()
                    .getStringArray(R.array.bares).length;

            baresResenados = preferencias.obtenerBaresResenados(cantidadBares);

            actualizarProgresoRuta();
            actualizarConexion();
        }
    }

    private void actualizarProgresoRuta() {

        int cantidadBaresResenados = 0;

        for (boolean resenado : baresResenados) {
            if (resenado) {
                cantidadBaresResenados++;
            }
        }

        pbRuta.setMax(baresResenados.length);
        pbRuta.setProgress(cantidadBaresResenados);

        tvProgresoRuta.setText(
                getString(
                        R.string.progreso_formato,
                        cantidadBaresResenados
                )
        );
    }



    private void actualizarConexion() {

        ConnectivityManager gestor = (ConnectivityManager)
                getSystemService(Context.CONNECTIVITY_SERVICE);

        if (gestor == null) {
            tvEstadoConexion.setText(R.string.estado_sin_conexion);
            return;
        }

        Network[] redes = gestor.getAllNetworks();

        boolean conectado = false;

        for (Network red : redes) {

            NetworkCapabilities capacidades =
                    gestor.getNetworkCapabilities(red);

            if (capacidades == null
                    || !capacidades.hasCapability(
                    NetworkCapabilities.NET_CAPABILITY_INTERNET)) {
                continue;
            }

            if (capacidades.hasTransport(
                    NetworkCapabilities.TRANSPORT_WIFI)) {

                tvEstadoConexion.setText(R.string.estado_wifi);
                conectado = true;
                break;

            } else if (capacidades.hasTransport(
                    NetworkCapabilities.TRANSPORT_CELLULAR)) {

                tvEstadoConexion.setText(R.string.estado_datos);
                conectado = true;
                break;

            } else if (capacidades.hasTransport(
                    NetworkCapabilities.TRANSPORT_ETHERNET)) {

                tvEstadoConexion.setText(R.string.estado_ethernet);
                conectado = true;
                break;
            }
        }

        if (!conectado) {
            tvEstadoConexion.setText(R.string.estado_sin_conexion);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_ajustes) {

            Intent intent = new Intent(MainActivity.this, AjustesActivity.class
            );

            startActivity(intent);
            return true;

        } else if (id == R.id.menu_acerca) {

            new AlertDialog.Builder(this)
                    .setTitle(R.string.acerca_titulo)
                    .setMessage(R.string.acerca_mensaje)
                    .setPositiveButton(android.R.string.ok, null)
                    .show();

            return true;

        } else if (id == R.id.menu_compartir) {

            Intent compartir = new Intent(Intent.ACTION_SEND);
            compartir.setType("text/plain");
            compartir.putExtra(Intent.EXTRA_TEXT, getString(R.string.compartir_texto)
            );

            startActivity(Intent.createChooser(compartir, getString(R.string.menu_compartir)
            ));

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
    private void actualizarSaludo() {

        String nombre = preferencias.obtenerNombre();

        if (nombre == null || nombre.trim().isEmpty()
                || nombre.equals("Usuario")) {

            tvSaludo.setText(R.string.saludo_inicial);

        } else {

            tvSaludo.setText(
                    getString(R.string.saludo_personalizado, nombre)
            );
        }
    }

    private void crearCanalNotificaciones() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel canal = new NotificationChannel(
                    Constantes.CANAL_NOTIFICACIONES,
                    getString(R.string.canal_notificaciones),
                    NotificationManager.IMPORTANCE_DEFAULT
            );

            canal.setDescription(
                    getString(R.string.descripcion_canal_notificaciones)
            );

            NotificationManager gestor = getSystemService(NotificationManager.class);

            if (gestor != null) {
                gestor.createNotificationChannel(canal);
            }
        }
    }

    private void solicitarPermisoNotificaciones() {
        if (Build.VERSION.SDK_INT >= 33
                && preferencias.obtenerNotificaciones()
                && ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
        ) != PackageManager.PERMISSION_GRANTED) {

            solicitudPermisoNotificaciones.launch(
                    Manifest.permission.POST_NOTIFICATIONS
            );
        }
    }

}
