package es.dam.gastrovote.rodriguezmorales;

//Ginés Rodríguez Morales 2 DAM

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;

public class AjustesActivity extends AppCompatActivity {

    private Preferencias preferencias;
    private EditText etNombreUsuario;
    private SwitchCompat swNotificaciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajustes);

        preferencias = new Preferencias(this);

        Toolbar toolbar = findViewById(R.id.toolbarAjustes);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etNombreUsuario = findViewById(R.id.etNombreUsuario);
        swNotificaciones = findViewById(R.id.swNotificaciones);
        Button btnGuardarAjustes = findViewById(R.id.btnGuardarAjustes);

        etNombreUsuario.setText(preferencias.obtenerNombre());
        swNotificaciones.setChecked(preferencias.obtenerNotificaciones());

        btnGuardarAjustes.setOnClickListener(v -> guardarAjustes());
    }

    private void guardarAjustes() {

        String nombre = etNombreUsuario.getText().toString().trim();

        if (!nombre.isEmpty()) {
            preferencias.guardarNombre(nombre);
        }

        preferencias.guardarNotificaciones(
                swNotificaciones.isChecked()
        );

        Toast.makeText(this, R.string.ajustes_guardados, Toast.LENGTH_SHORT).show();

        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}