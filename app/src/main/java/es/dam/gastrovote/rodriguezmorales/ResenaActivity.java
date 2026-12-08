package es.dam.gastrovote.rodriguezmorales;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.SeekBar;
import android.widget.RadioGroup;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import androidx.appcompat.widget.SwitchCompat;
import android.widget.TextView;
import android.widget.Toast;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import androidx.activity.OnBackPressedCallback;
//Ginés Rodríguez Morales 2 DAM

public class ResenaActivity extends AppCompatActivity {


        // Arrays para almacenar
        // los datos de los bares y sus tapas
        private String[] nombresBares;
        private String[] nombresTapas;

        private String[] preciosBase;



        //posicion del bar actual
        private int barActual = 0;

        // Elementos del selector de bares

        private TextView tvNombreBar;


        // Información de la tapa seleccionada
        private TextView tvNombreTapa;

        // Puntuacion y opinion de la resena
        private RatingBar rbPuntuacion;
        private TextView tvOpinionPuntuacion;

        // Tamaño ración
        private RadioGroup rgTamano;
        // Calidad-precio
        private SeekBar sbCalidadPrecio;
        private TextView tvCalidadPrecio;
        private CheckBox cbVegetariana;
        private CheckBox cbSinGluten;
        private CheckBox cbPicante;


        private SwitchCompat swMeGusta;
        private TextView tvMeGusta;
        private CheckBox cbEstudiante;

        private EditText etComentario;
        private TextView tvContadorCaracteres;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_resena);
            //la toolbar
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            setSupportActionBar(toolbar);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }

            toolbar.setNavigationOnClickListener(v ->
                    getOnBackPressedDispatcher().onBackPressed()
            );
            //cargo datos del array.xml
            nombresBares = getResources().getStringArray(R.array.bares);
            nombresTapas = getResources().getStringArray(R.array.tapas);
            preciosBase = getResources().getStringArray(R.array.precios_base);

            barActual = getIntent().getIntExtra(
                    Constantes.EXTRA_POSICION_BAR, -1
            );

            if (barActual < 0 || barActual >= nombresBares.length) {
                Toast.makeText(this, "Bar no válido", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }



            swMeGusta = findViewById(R.id.swMeGusta);
            tvMeGusta = findViewById(R.id.tvMeGusta);
            cbEstudiante = findViewById(R.id.cbEstudiante);

            etComentario = findViewById(R.id.etComentario);
            tvContadorCaracteres = findViewById(R.id.tvContadorCaracteres);

            // Conectar los elementos del selector
            tvNombreBar = findViewById(R.id.tvNombreBar);

            // Conectar los elementos de la tapa
            tvNombreTapa = findViewById(R.id.tvNombreTapa);
            rbPuntuacion = findViewById(R.id.rbPuntuacion);
            tvOpinionPuntuacion = findViewById(R.id.tvOpinionPuntuacion);
            rgTamano = findViewById(R.id.rgTamano);
            cbVegetariana = findViewById(R.id.cbVegetariana);
            cbSinGluten = findViewById(R.id.cbSinGluten);
            cbPicante = findViewById(R.id.cbPicante);
            //sb = seekbar, tv = textView
            sbCalidadPrecio = findViewById(R.id.sbCalidadPrecio);
            tvCalidadPrecio = findViewById(R.id.tvCalidadPrecio);

            Button btnLimpiar = findViewById(R.id.btnLimpiar);
            Button btnPublicarResena = findViewById(R.id.btnPublicarResena);

            etComentario.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    tvContadorCaracteres.setText(s.length() + "/200");
                }

                @Override
                public void afterTextChanged(Editable s) {
                }
            });

            sbCalidadPrecio.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    tvCalidadPrecio.setText(getString(R.string.calidad_precio_valor, progress));
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {
                }
            });

            swMeGusta.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    tvMeGusta.setText(R.string.me_gusta_activado);
                } else {
                    tvMeGusta.setText(R.string.me_gusta_inicial);
                }
            });

            cbEstudiante.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    Toast.makeText(this, R.string.toast_carnet, Toast.LENGTH_SHORT).show();
                }
            });

            btnPublicarResena.setOnClickListener(v -> publicarResena());
            btnLimpiar.setOnClickListener(v -> limpiarFormulario());

            rbPuntuacion.setOnRatingBarChangeListener((ratingBar, rating, fromUser) -> {

                if (rating == 0) {
                    tvOpinionPuntuacion.setText(R.string.opinion_sin_puntuar);
                } else if (rating <= 2) {
                    tvOpinionPuntuacion.setText(R.string.opinion_mejorable);
                } else if (rating <= 3) {
                    tvOpinionPuntuacion.setText(R.string.opinion_correcta);
                } else if (rating <= 4) {
                    tvOpinionPuntuacion.setText(R.string.opinion_muy_buena);
                } else {
                    tvOpinionPuntuacion.setText(R.string.opinion_espectacular);
                }
            });
            //para que siempre muestre el primer bar al iniciar
            actualizarBar();

            getOnBackPressedDispatcher().addCallback(this,
                    new OnBackPressedCallback(true) {
                        @Override
                        public void handleOnBackPressed() {

                            if (hayDatosIntroducidos()) {
                                new AlertDialog.Builder(ResenaActivity.this)
                                        .setTitle("¿Descartar la reseña?")
                                        .setMessage("Si sales ahora, perderás los cambios que has realizado.")
                                        .setPositiveButton("Descartar", (dialog, which) -> {
                                            setResult(RESULT_CANCELED);
                                            finish();
                                        })
                                        .setNegativeButton("Seguir escribiendo", null)
                                        .show();
                            } else {
                                finish();
                            }
                        }
                    });
        }

        private void publicarResena() {
            if (rbPuntuacion.getRating() == 0) {
                Toast.makeText(this, R.string.toast_puntuar, Toast.LENGTH_SHORT).show();
                return;
            }
            double precioBase;

            try {
                precioBase = Double.parseDouble(preciosBase[barActual].replace(',', '.'));
            } catch (NumberFormatException e) {
                Toast.makeText(this, R.string.toast_precio_valido, Toast.LENGTH_SHORT).show();
                return;
            }

            double multiplicador = 1;
            int tamanoSeleccionado = rgTamano.getCheckedRadioButtonId();
            String tamano;

            if (tamanoSeleccionado == R.id.rbMediaRacion) {
                multiplicador = 2;
                tamano = getString(R.string.tamano_media_racion);
            } else if (tamanoSeleccionado == R.id.rbRacion) {
                multiplicador = 3;
                tamano = getString(R.string.tamano_racion);
            } else {
                tamano = getString(R.string.tamano_tapa);
            }

            double precio = precioBase * multiplicador;

            double descuento = 0;

            if (cbEstudiante.isChecked()) {
                descuento = precio * 0.10;
            }

            double precioFinal = precio - descuento;

            String meGusta = swMeGusta.isChecked()
                    ? getString(R.string.si)
                    : getString(R.string.no);
            String etiquetas = "";

            if (cbVegetariana.isChecked()) {
                etiquetas += getString(R.string.vegetariana) + ", ";
            }

            if (cbSinGluten.isChecked()) {
                etiquetas += getString(R.string.sin_gluten) + ", ";
            }

            if (cbPicante.isChecked()) {
                etiquetas += getString(R.string.picante) + ", ";
            }

            if (etiquetas.isEmpty()) {
                etiquetas = getString(R.string.etiquetas_ninguna);
            } else {
                etiquetas = etiquetas.substring(0, etiquetas.length() - 2);
            }


            String comentario = etComentario.getText().toString().trim();
            //si no escribe reseña, saldra que no escribio reseña
            if (comentario.isEmpty()) {
                comentario = getString(R.string.etiquetas_ninguna);
            }


            DecimalFormat formato = new DecimalFormat(
                    "0.00",
                    //asi coge el formato del idioma del dispositivo
                    DecimalFormatSymbols.getInstance(Locale.getDefault())
            );


            String resumen = getString(
                    R.string.resumen_resena,
                    nombresTapas[barActual],
                    nombresBares[barActual],
                    tamano,
                    formato.format(precioBase),
                    formato.format(precio),
                    formato.format(descuento),
                    formato.format(precioFinal),
                    formato.format(rbPuntuacion.getRating()),
                    sbCalidadPrecio.getProgress(),
                    meGusta,
                    etiquetas,
                    comentario
            );




            Preferencias preferencias = new Preferencias(this);

            boolean[] baresResenados =
                    preferencias.obtenerBaresResenados(nombresBares.length);

            int baresAntes = 0;

            for (boolean resenado : baresResenados) {
                if (resenado) {
                    baresAntes++;
                }
            }

            baresResenados[barActual] = true;

            preferencias.guardarBaresResenados(baresResenados);
            preferencias.guardarResena(barActual, resumen);

            int baresDespues = 0;

            for (boolean resenado : baresResenados) {
                if (resenado) {
                    baresDespues++;
                }
            }

            mostrarNotificaciones(baresDespues, baresAntes < nombresBares.length
                    && baresDespues == nombresBares.length);

            Intent resultado = new Intent();
            resultado.putExtra(Constantes.EXTRA_RESENA, resumen);

            setResult(RESULT_OK, resultado);
            finish();

        }

        private void limpiarFormulario() {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_limpiar_titulo)
                    .setMessage(R.string.dialog_limpiar_mensaje)
                    .setPositiveButton(R.string.dialog_limpiar_confirmar, (dialog, which) -> {

                        rbPuntuacion.setRating(0);

                        rgTamano.check(R.id.rbTapa);

                        sbCalidadPrecio.setProgress(5);

                        cbVegetariana.setChecked(false);
                        cbSinGluten.setChecked(false);
                        cbPicante.setChecked(false);

                        swMeGusta.setChecked(false);
                        tvMeGusta.setText(R.string.me_gusta_inicial);

                        cbEstudiante.setChecked(false);

                        etComentario.setText("");

                        tvOpinionPuntuacion.setText(R.string.opinion_sin_puntuar);


                        Toast.makeText(this, R.string.toast_formulario_limpio,
                                Toast.LENGTH_SHORT).show();

                    })
                    .setNegativeButton(R.string.dialog_limpiar_cancelar, null)
                    .show();
        }

        // Actualizar la información del bar seleccionado
        private void actualizarBar() {
            tvNombreBar.setText(nombresBares[barActual]);
            tvNombreTapa.setText(nombresTapas[barActual]);
        }
    private boolean hayDatosIntroducidos() {

        return rbPuntuacion.getRating() > 0
                || !etComentario.getText().toString().trim().isEmpty()
                || cbVegetariana.isChecked()
                || cbSinGluten.isChecked()
                || cbPicante.isChecked()
                || swMeGusta.isChecked()
                || cbEstudiante.isChecked()
                || rgTamano.getCheckedRadioButtonId() != R.id.rbTapa
                || sbCalidadPrecio.getProgress() != 5;
    }
    private void mostrarNotificaciones(int cantidad, boolean rutaCompletada) {

        Preferencias preferencias = new Preferencias(this);

        if (!preferencias.obtenerNotificaciones()) {
            return;
        }

        if (Build.VERSION.SDK_INT >= 33
                && ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
        ) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        NotificationManagerCompat gestor = NotificationManagerCompat.from(this);

        if (!gestor.areNotificationsEnabled()) {
            return;
        }

        NotificationCompat.Builder notificacionResena =
                new NotificationCompat.Builder(this, Constantes.CANAL_NOTIFICACIONES)
                        .setSmallIcon(R.mipmap.ic_launcher)
                        .setContentTitle(getString(R.string.notificacion_resena_titulo))
                        .setContentText(getString(
                                R.string.notificacion_resena_texto,
                                cantidad
                        ))
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                        .setAutoCancel(true);

        gestor.notify(
                Constantes.ID_NOTIFICACION_RESENA,
                notificacionResena.build()
        );

        if (rutaCompletada) {
            NotificationCompat.Builder notificacionRuta =
                    new NotificationCompat.Builder(this, Constantes.CANAL_NOTIFICACIONES)
                            .setSmallIcon(R.mipmap.ic_launcher)
                            .setContentTitle(getString(R.string.notificacion_ruta_titulo))
                            .setContentText(getString(R.string.notificacion_ruta_texto))
                            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                            .setAutoCancel(true);

            gestor.notify(
                    Constantes.ID_NOTIFICACION_RUTA,
                    notificacionRuta.build()
            );
        }
    }
    }


