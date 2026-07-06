package com.example.tp6_android_grupo10;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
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
    private EditText etOtrosEstudios;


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
        etOtrosEstudios = findViewById(R.id.etOtrosEstudios);

        recibirDatosFormularioAnterior();

        rgEstudios.setOnCheckedChangeListener((group, checkedId) -> {

            if (checkedId == R.id.rbOtros) {
                etOtrosEstudios.setVisibility(View.VISIBLE);
                etOtrosEstudios.requestFocus();
            } else {
                etOtrosEstudios.setVisibility(View.GONE);
                etOtrosEstudios.setText("");
            }

        });

        swRecibirInformacion.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if  (isChecked){
                swRecibirInformacion.setText("Sí");
            }
            else{
                swRecibirInformacion.setText("No");
            }
        });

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

        OpenHelper.OpenHelper dbHelper =
                new OpenHelper.OpenHelper(this, "AgendaContactos.db", null, 1);

        boolean existe = dbHelper.existeContacto(nombre, apellido, telefono);

        if (existe) {
            Toast.makeText(this,
                    "El contacto ya existe en la base de datos",
                    Toast.LENGTH_LONG).show();
            return;
        }

        try {
            com.example.tp6_android_grupo10.Entidad.Persona personaNueva =
                    new com.example.tp6_android_grupo10.Entidad.Persona(
                            nombre,
                            apellido,
                            telefono,
                            tipoTelefono,
                            email,
                            tipoEmail,
                            direccion,
                            fechaNacimiento,
                            nivelEstudios,
                            intereses,
                            recibeInformacion
                    );

            dbHelper.insertarRegistro(personaNueva);

            Toast.makeText(this,
                    "Contacto guardado correctamente en SQLite",
                    Toast.LENGTH_LONG).show();

            Intent intent = new Intent(this, ListaDeContactos.class);
            startActivity(intent);
            finish();
        } catch (Exception e) {
            Toast.makeText(this,
                    "Error al guardar en la base de datos: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        }
    }


    private boolean validarMasDatos() {
        if (rgEstudios.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Debe seleccionar un nivel de estudios", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (rgEstudios.getCheckedRadioButtonId() == R.id.rbOtros) {

            String otros = etOtrosEstudios.getText().toString().trim();

            if (otros.isEmpty()) {
                Toast.makeText(this, "Debe especificar el nivel de estudios", Toast.LENGTH_SHORT).show();
                etOtrosEstudios.requestFocus();
                return false;
            }

            if (otros.length() < 3) {
                Toast.makeText(this, "El nivel de estudios debe tener al menos 3 caracteres", Toast.LENGTH_SHORT).show();
                etOtrosEstudios.requestFocus();
                return false;
            }

            if (otros.matches("[0-9 ]+")) {
                Toast.makeText(this, "El nivel de estudios no puede ser solo números", Toast.LENGTH_SHORT).show();
                etOtrosEstudios.requestFocus();
                return false;
            }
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

        if (idSeleccionado == R.id.rbOtros) {

            return etOtrosEstudios.getText().toString().trim();

        }

        return rbSeleccionado.getText().toString();
    }

    private String obtenerIntereses() {
        String intereses = "";

        if (cbDeporte.isChecked()) {
            intereses += "Deporte";
        }

        if (cbMusica.isChecked()) {
            if (!intereses.isEmpty()) intereses += ", ";
            intereses += "Música";
        }

        if (cbArte.isChecked()) {
            if (!intereses.isEmpty()) intereses += ", ";
            intereses += "Arte";
        }

        if (cbTecnologia.isChecked()) {
            if (!intereses.isEmpty()) intereses += ", ";
            intereses += "Tecnología";
        }

        return intereses;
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