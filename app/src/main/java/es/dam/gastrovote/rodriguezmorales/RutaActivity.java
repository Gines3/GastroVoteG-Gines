
package es.dam.gastrovote.rodriguezmorales;

//Ginés Rodríguez Morales 2 DAM

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class RutaActivity extends AppCompatActivity {

    private Preferencias preferencias;
    private boolean[] baresResenados;
    private boolean[] favoritos;

    private LinearLayout contenedorBares;

    private String[] bares;
    private String[] tapas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ruta);

        preferencias = new Preferencias(this);

        Toolbar toolbar = findViewById(R.id.toolbarRuta);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        contenedorBares = findViewById(R.id.contenedorBares);

        bares = getResources().getStringArray(R.array.bares);
        tapas = getResources().getStringArray(R.array.tapas);

        cargarDatos();
        mostrarBares();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (preferencias != null && contenedorBares != null) {
            cargarDatos();
            mostrarBares();
        }
    }

    private void cargarDatos() {
        baresResenados = preferencias.obtenerBaresResenados(bares.length);
        favoritos = preferencias.obtenerFavoritos(bares.length);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private void mostrarBares() {

        contenedorBares.removeAllViews();

        for (int i = 0; i < bares.length; i++) {

            final int posicion = i;

            LinearLayout tarjeta = new LinearLayout(this);
            tarjeta.setOrientation(LinearLayout.VERTICAL);
            tarjeta.setPadding(16, 14, 16, 14);
            tarjeta.setBackgroundResource(R.drawable.fondo_tarjeta);

            LinearLayout.LayoutParams parametros =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            parametros.setMargins(0, 0, 0, 12);
            tarjeta.setLayoutParams(parametros);

            LinearLayout filaSuperior = new LinearLayout(this);
            filaSuperior.setOrientation(LinearLayout.HORIZONTAL);
            filaSuperior.setGravity(Gravity.CENTER_VERTICAL);

            TextView nombreBar = new TextView(this);
            nombreBar.setText(bares[i]);
            nombreBar.setTextSize(18);
            nombreBar.setTypeface(null, Typeface.BOLD);
            nombreBar.setTextColor(Color.BLACK);

            nombreBar.setLayoutParams(new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1
            ));

            TextView botonFavorito = new TextView(this);
            botonFavorito.setText(
                    favoritos[i]
                            ? R.string.texto_favorito
                            : R.string.texto_no_favorito
            );
            botonFavorito.setTextSize(25);
            botonFavorito.setTextColor(Color.RED);
            botonFavorito.setGravity(Gravity.CENTER);

            filaSuperior.addView(nombreBar);

            // Marca si el bar ya ha sido reseñado
            if (baresResenados[i]) {
                TextView marcaResenada = new TextView(this);
                marcaResenada.setText(R.string.marca_resenada);
                marcaResenada.setTextSize(20);
                marcaResenada.setTextColor(getColor(R.color.color_principal));
                marcaResenada.setPadding(0, 0, 12, 0);

                filaSuperior.addView(marcaResenada);
            }

            filaSuperior.addView(botonFavorito);

            TextView nombreTapa = new TextView(this);
            nombreTapa.setText(getString(R.string.texto_tapa, tapas[i]));
            nombreTapa.setTextSize(15);
            nombreTapa.setTextColor(Color.DKGRAY);

            TextView estadoResena = new TextView(this);
            estadoResena.setText(
                    baresResenados[i]
                            ? R.string.texto_resenado
                            : R.string.texto_sin_resenar
            );
            estadoResena.setTextSize(14);
            estadoResena.setTextColor(Color.DKGRAY);

            botonFavorito.setOnClickListener(v -> {
                favoritos[posicion] = !favoritos[posicion];

                preferencias.guardarFavoritos(favoritos);

                botonFavorito.setText(
                        favoritos[posicion]
                                ? R.string.texto_favorito
                                : R.string.texto_no_favorito
                );
            });

            tarjeta.setOnClickListener(v -> {
                Intent intent = new Intent(
                        RutaActivity.this,
                        DetalleBarActivity.class
                );

                intent.putExtra(
                        Constantes.EXTRA_POSICION_BAR,
                        posicion
                );

                startActivity(intent);
            });

            tarjeta.addView(filaSuperior);
            tarjeta.addView(nombreTapa);
            tarjeta.addView(estadoResena);

            contenedorBares.addView(tarjeta);
        }
    }
}
