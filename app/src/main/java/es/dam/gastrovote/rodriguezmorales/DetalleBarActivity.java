
package es.dam.gastrovote.rodriguezmorales;

//Ginés Rodríguez Morales 2 DAM

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DetalleBarActivity extends AppCompatActivity {


    private int posicionBar;

    private TextView tvUltimaResena;

    private ActivityResultLauncher<Intent> lanzadorResena;


    private String[] bares;
    private String[] tapas;
    private String[] direcciones;
    private String[] telefonos;
    private String[] webs;

    private boolean[] favoritos;
    private Preferencias preferencias;

    private Button btnFavorito;
    private Button btnWeb;
    private TextView tvEstadoConexion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_bar);

        lanzadorResena = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                resultado -> {
                    if (resultado.getResultCode() == RESULT_OK
                            && resultado.getData() != null) {

                        String resena = resultado.getData().getStringExtra(
                                Constantes.EXTRA_RESENA
                        );

                        if (resena != null) {
                            tvUltimaResena.setText(resena);
                        }
                    }
                }
        );

        preferencias = new Preferencias(this);

        Toolbar toolbar = findViewById(R.id.toolbarDetalle);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        posicionBar = getIntent().getIntExtra(
                Constantes.EXTRA_POSICION_BAR, -1
        );

        bares = getResources().getStringArray(R.array.bares);
        tapas = getResources().getStringArray(R.array.tapas);
        direcciones = getResources().getStringArray(R.array.direcciones);
        telefonos = getResources().getStringArray(R.array.telefonos);
        webs = getResources().getStringArray(R.array.webs);

        if (posicionBar < 0 || posicionBar >= bares.length) {
            finish();
            return;
        }

        String[] descripciones = getResources().getStringArray(
                R.array.descripciones_tapas
        );

        String[] precios = getResources().getStringArray(
                R.array.precios_base
        );

        String[] valoraciones = getResources().getStringArray(
                R.array.valoraciones
        );

        favoritos = preferencias.obtenerFavoritos(bares.length);

        TextView tvNombreBar = findViewById(R.id.tvNombreBar);
        TextView tvNombreTapa = findViewById(R.id.tvNombreTapa);
        TextView tvDescripcion = findViewById(R.id.tvDescripcion);
        TextView tvPrecio = findViewById(R.id.tvPrecio);
        TextView tvValoracion = findViewById(R.id.tvValoracion);
        TextView tvDireccion = findViewById(R.id.tvDireccion);
        TextView tvTelefono = findViewById(R.id.tvTelefono);

        tvUltimaResena = findViewById(R.id.tvUltimaResena);

        btnFavorito = findViewById(R.id.btnFavorito);
        btnWeb = findViewById(R.id.btnWeb);
        tvEstadoConexion = findViewById(R.id.tvEstadoConexion);

        Button btnLlamar = findViewById(R.id.btnLlamar);
        Button btnComoLlegar = findViewById(R.id.btnComoLlegar);
        Button btnCompartir = findViewById(R.id.btnCompartir);

        Button btnEscribirResena = findViewById(R.id.btnEscribirResena);

        btnEscribirResena.setOnClickListener(v -> {
            Intent intent = new Intent(DetalleBarActivity.this, ResenaActivity.class
            );

            intent.putExtra(Constantes.EXTRA_POSICION_BAR, posicionBar
            );

            lanzadorResena.launch(intent);
        });

        tvNombreBar.setText(bares[posicionBar]);
        tvNombreTapa.setText(tapas[posicionBar]);
        tvDescripcion.setText(descripciones[posicionBar]);

        tvPrecio.setText(getString(
                R.string.etiqueta_precio,
                precios[posicionBar]
        ));

        tvValoracion.setText(getString(
                R.string.etiqueta_valoracion,
                valoraciones[posicionBar]
        ));

        tvDireccion.setText(getString(
                R.string.etiqueta_direccion,
                direcciones[posicionBar]
        ));

        tvTelefono.setText(getString(
                R.string.etiqueta_telefono,
                telefonos[posicionBar]
        ));

        actualizarBotonFavorito();
        //recuperar ultima reseña
        String ultimaResena = preferencias.obtenerResena(posicionBar);

        if (!ultimaResena.isEmpty()) {
            tvUltimaResena.setText(ultimaResena);
        }

        btnFavorito.setOnClickListener(v -> {
            favoritos[posicionBar] = !favoritos[posicionBar];
            preferencias.guardarFavoritos(favoritos);
            actualizarBotonFavorito();
        });

        btnLlamar.setOnClickListener(v -> llamarBar());
        btnWeb.setOnClickListener(v -> abrirWeb());
        btnComoLlegar.setOnClickListener(v -> abrirMapa());
        btnCompartir.setOnClickListener(v -> compartirBar());

        actualizarConexion();
    }

    private void actualizarBotonFavorito() {
        if (favoritos[posicionBar]) {
            btnFavorito.setText(R.string.quitar_favorito);
        } else {
            btnFavorito.setText(R.string.marcar_favorito);
        }
    }

    private void llamarBar() {
        Intent intent = new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:" + telefonos[posicionBar])
        );

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            mostrarErrorAplicacion();
        }
    }

    private void abrirWeb() {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(webs[posicionBar]));

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            mostrarErrorAplicacion();
        }
    }

    private void abrirMapa() {
        Uri ubicacion = Uri.parse(
                "geo:0,0?q=" + Uri.encode(direcciones[posicionBar])
        );

        Intent intent = new Intent(Intent.ACTION_VIEW, ubicacion);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            mostrarErrorAplicacion();
        }
    }

    private void compartirBar() {
        String texto = "Estoy probando la " + tapas[posicionBar] + " de "
                + bares[posicionBar]
                + " en la ruta de la tapa con GastroVote";

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, texto);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(Intent.createChooser(
                    intent,
                    getString(R.string.compartir_bar)
            ));
        } else {
            mostrarErrorAplicacion();
        }
    }


    private void actualizarConexion() {

        ConnectivityManager gestor = (ConnectivityManager)
                getSystemService(Context.CONNECTIVITY_SERVICE);

        if (gestor == null) {
            mostrarSinConexion();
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

                tvEstadoConexion.setText(R.string.conexion_wifi);
                btnWeb.setEnabled(true);
                conectado = true;
                break;

            } else if (capacidades.hasTransport(
                    NetworkCapabilities.TRANSPORT_CELLULAR)) {

                tvEstadoConexion.setText(R.string.conexion_datos);
                btnWeb.setEnabled(true);
                conectado = true;
                break;

            } else if (capacidades.hasTransport(
                    NetworkCapabilities.TRANSPORT_ETHERNET)) {

                tvEstadoConexion.setText(R.string.conexion_ethernet);
                btnWeb.setEnabled(true);
                conectado = true;
                break;
            }
        }

        if (!conectado) {
            mostrarSinConexion();
        }
    }


    private void mostrarSinConexion() {
        tvEstadoConexion.setText(R.string.conexion_sin_red);
        btnWeb.setEnabled(false);
    }

    private void mostrarErrorAplicacion() {
        Toast.makeText(
                this,
                R.string.no_app_disponible,
                Toast.LENGTH_SHORT
        ).show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
