package com.example.tp6_android_grupo10;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MasDatosContacto extends AppCompatActivity {

    private RadioGroup rgEstudios;
    private CheckBox cbDeporte;
    private CheckBox cbMusica;
    private CheckBox cbArte;
    private CheckBox cbTecnologia;
    private Switch swRecibirInformacion;

    private String nombre;
    private String apellido;
    private String telefono;
    private String tipoTelefono;
    private String email;
    private String tipoEmail;
    private String direccion;
    private String fechaNacimiento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.mas_datos_contacto);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rgEstudios = findViewById(R.id.rgEstudios);
        cbDeporte = findViewById(R.id.cbDeporte);
        cbMusica = findViewById(R.id.cbMusica);
        cbArte = findViewById(R.id.cbArte);
        cbTecnologia = findViewById(R.id.cbTecnologia);
        swRecibirInformacion = findViewById(R.id.swRecibirInformacion);

        recibirDatosFormularioAnterior();
    }

    private void recibirDatosFormularioAnterior() {
        Intent intent = getIntent();

        nombre = intent.getStringExtra("nombre");
        apellido = intent.getStringExtra("apellido");
        telefono = intent.getStringExtra("telefono");
        tipoTelefono = intent.getStringExtra("tipoTelefono");
        email = intent.getStringExtra("email");
        tipoEmail = intent.getStringExtra("tipoEmail");
        direccion = intent.getStringExtra("direccion");
        fechaNacimiento = intent.getStringExtra("fechaNacimiento");
    }

    public void guardarContacto(View view) {
        if (!validarMasDatos()) {
            return;
        }

        String nivelEstudios = obtenerNivelEstudios();
        String intereses = obtenerIntereses();
        String recibeInformacion = swRecibirInformacion.isChecked() ? "Sí" : "No";

        Toast.makeText(
                this,
                "Datos validados correctamente. Próximo paso: guardar en SQLite.",
                Toast.LENGTH_LONG
        ).show();

        /*
         En el próximo aporte se debería guardar:
         nombre, apellido, telefono, tipoTelefono, email, tipoEmail,
         direccion, fechaNacimiento, nivelEstudios, intereses, recibeInformacion
         en SQLite.
        */
    }

    private boolean validarMasDatos() {
        if (rgEstudios.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Debe seleccionar un nivel de estudios", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!cbDeporte.isChecked()
                && !cbMusica.isChecked()
                && !cbArte.isChecked()
                && !cbTecnologia.isChecked()) {
            Toast.makeText(this, "Debe seleccionar al menos un interés", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private String obtenerNivelEstudios() {
        int idSeleccionado = rgEstudios.getCheckedRadioButtonId();
        RadioButton rbSeleccionado = findViewById(idSeleccionado);
        return rbSeleccionado.getText().toString();
    }

    private String obtenerIntereses() {
        String intereses = "";

        if (cbDeporte.isChecked()) {
            intereses += "Deporte ";
        }

        if (cbMusica.isChecked()) {
            intereses += "Música ";
        }

        if (cbArte.isChecked()) {
            intereses += "Arte ";
        }

        if (cbTecnologia.isChecked()) {
            intereses += "Tecnología ";
        }

        return intereses.trim();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.opcion1) {
            Intent intent = new Intent(this, AgregarContactos.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.opcion2) {
            Intent intent = new Intent(this, ListaDeContactos.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}