
package es.dam.gastrovote.rodriguezmorales;

//Ginés Rodríguez Morales 2 DAM

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private TextView tvSaludo;
    private TextView tvProgresoRuta;
    private TextView tvEstadoConexion;
    private ProgressBar pbRuta;

    private Preferencias preferencias;
    private boolean[] baresResenados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        preferencias = new Preferencias(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvSaludo = findViewById(R.id.tvSaludo);
        tvProgresoRuta = findViewById(R.id.tvProgresoRuta);
        tvEstadoConexion = findViewById(R.id.tvEstadoConexion);
        pbRuta = findViewById(R.id.pbRuta);

        String nombre = preferencias.obtenerNombre();

        if (nombre.equals("Usuario") || nombre.trim().isEmpty()) {
            tvSaludo.setText(R.string.saludo_inicial);
        } else {
            tvSaludo.setText(
                    getString(R.string.saludo_personalizado, nombre)
            );
        }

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

        Network red = gestor.getActiveNetwork();

        if (red == null) {
            tvEstadoConexion.setText(R.string.estado_sin_conexion);
            return;
        }

        NetworkCapabilities capacidades =
                gestor.getNetworkCapabilities(red);

        if (capacidades == null) {
            tvEstadoConexion.setText(R.string.estado_sin_conexion);

        } else if (capacidades.hasTransport(
                NetworkCapabilities.TRANSPORT_WIFI)) {

            tvEstadoConexion.setText(R.string.estado_wifi);

        } else if (capacidades.hasTransport(
                NetworkCapabilities.TRANSPORT_CELLULAR)) {

            tvEstadoConexion.setText(R.string.estado_datos);

        } else {
            tvEstadoConexion.setText(R.string.estado_sin_conexion);
        }
    }
}
