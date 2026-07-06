package com.example.tp6_android_grupo10;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import android.app.DatePickerDialog;
import java.util.Calendar;
import android.widget.Spinner;


import java.util.regex.Pattern;

public class AgregarContactos extends AppCompatActivity {
private EditText etNombre;
private EditText etApellido;
private EditText etTelefono;
private EditText etEmail;
private EditText etDireccion;
private EditText etFechaNacimiento;
private Spinner spTipoTelefono;
private Spinner spTipoEmail;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.agregar_contacto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
      etNombre=findViewById(R.id.etNombre);
      etApellido=findViewById(R.id.etApellido);
      etTelefono=findViewById(R.id.etTelefono);
      etEmail=findViewById(R.id.etEmail);
      etDireccion=findViewById(R.id.etDireccion);
      etFechaNacimiento=findViewById(R.id.etFechaNacimiento);
      etFechaNacimiento.setOnClickListener(v -> mostrarDatePicker());
      spTipoTelefono=findViewById(R.id.spTipoTelefono);
      spTipoEmail=findViewById(R.id.spTipoEmail);


        limpiarPrimeraVez(etNombre, "Nombre");
        limpiarPrimeraVez(etApellido, "Apellido");
        limpiarPrimeraVez(etTelefono, "Teléfono");
        limpiarPrimeraVez(etEmail, "Email");
        limpiarPrimeraVez(etDireccion, "Dirección");
        limpiarPrimeraVez(etFechaNacimiento, "Fecha Nacimiento");

    }
    private void mostrarDatePicker() {

        Calendar calendario = Calendar.getInstance();

        DatePickerDialog datePicker = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {

                    String fecha = String.format("%02d/%02d/%04d",
                            dayOfMonth, month + 1, year);

                    etFechaNacimiento.setText(fecha);
                },
                calendario.get(Calendar.YEAR),
                calendario.get(Calendar.MONTH),
                calendario.get(Calendar.DAY_OF_MONTH)
        );

        datePicker.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePicker.show();
    }

    private void limpiarPrimeraVez(EditText editText, String textoInicial) {

        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() {

            boolean primeraVez = true;

            @Override
            public void onFocusChange(View v, boolean hasFocus) {

                if (hasFocus && primeraVez &&
                        editText.getText().toString().equals(textoInicial)) {

                    editText.setText("");
                    primeraVez = false;
                }
            }
        });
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

    public boolean validaciones(){

        boolean estado = true;
        etNombre.setError(null);
        etApellido.setError(null);
        etTelefono.setError(null);
        etEmail.setError(null);
        etDireccion.setError(null);
        etFechaNacimiento.setError(null);

        String nombre = etNombre.getText().toString().trim();

        if (nombre.length() < 3) {

            etNombre.setError("Mínimo 3 caracteres");
            estado = false;

        } else if (nombre.contains("  ")) {

            etNombre.setError("No se permiten espacios consecutivos");
            estado = false;

        } else if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {

            etNombre.setError("El nombre solo puede contener letras");
            estado = false;

        } else if (nombre.equals("Nombre")) {

            etNombre.setError("Debe ingresar su nombre");
            estado = false;
        }
        String apellido = etApellido.getText().toString().trim();

        if (apellido.length() < 3) {

            etApellido.setError("Mínimo 3 caracteres");
            estado = false;

        } else if (apellido.contains("  ")) {

            etApellido.setError("No se permiten espacios consecutivos");
            estado = false;

        } else if (!apellido.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {

            etApellido.setError("El apellido solo puede contener letras");
            estado = false;

        } else if (apellido.equals("Apellido")) {
            etApellido.setError("Debe ingresar su apellido");
            estado = false;
        }
        String telefono = etTelefono.getText().toString().trim();

        if (telefono.isEmpty() || telefono.equals("Teléfono")) {

            etTelefono.setError("Debe ingresar un teléfono");
            estado = false;

        } else {

            if (!telefono.matches("[0-9]+")) {

                etTelefono.setError("Solo se permiten números");
                estado = false;

            } else if (telefono.length() < 8 || telefono.length() > 15) {

                etTelefono.setError("Debe tener entre 8 y 15 dígitos");
                estado = false;

            }

        }
        String email = etEmail.getText().toString().trim();

        if (email.isEmpty() || email.equals("Email")) {

            etEmail.setError("Debe ingresar un email");
            estado = false;

        } else {

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

                etEmail.setError("Email inválido");
                estado = false;

            }

        }
        String fecha = etFechaNacimiento.getText().toString().trim();

        Pattern formatoFecha = Pattern.compile("^[0-9]{2}/[0-9]{2}/[0-9]{4}$");

        if (fecha.isEmpty() || fecha.equals("Fecha Nacimiento")) {

            etFechaNacimiento.setError("Debe ingresar una fecha");
            estado = false;

        } else {

            if (!formatoFecha.matcher(fecha).matches()) {

                etFechaNacimiento.setError("Formato inválido (DD/MM/AAAA)");
                estado = false;

            } else {

                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    sdf.setLenient(false);
                    Date fechaIngresada = sdf.parse(fecha);
                    Date hoy = new Date();
                    if (fechaIngresada.after(hoy)) {

                        etFechaNacimiento.setError("La fecha no puede ser mayor a hoy");
                        estado = false;
                    }
                } catch (ParseException e) {

                    etFechaNacimiento.setError("Fecha inválida");
                    estado = false;

                }
            }
        }

        String direccion = etDireccion.getText().toString().trim();

        if (direccion.isEmpty() || direccion.equals("Dirección")) {

            etDireccion.setError("Debe ingresar una dirección");
            estado = false;

        } else if (direccion.length() < 3) {

            etDireccion.setError("Mínimo 3 caracteres");
            estado = false;

        } else if (direccion.matches("[0-9 ]+")) {

            etDireccion.setError("La dirección no puede contener solo números");
            estado = false;
        }

        return estado;

    }
    public void eventoBoton(View view) {

        if (!validaciones()) {
            return;
        }

        String nombre = etNombre.getText().toString();
        String apellido = etApellido.getText().toString();
        String telefono = etTelefono.getText().toString();
        String email = etEmail.getText().toString();
        String tipoTelefono = spTipoTelefono.getSelectedItem().toString();
        String tipoEmail = spTipoEmail.getSelectedItem().toString();
        String direccion = etDireccion.getText().toString();
        String fechaNacimiento = etFechaNacimiento.getText().toString();

        Intent intent = new Intent(this, MasDatosContacto.class);
        intent.putExtra("nombre", nombre);
        intent.putExtra("apellido", apellido);
        intent.putExtra("telefono", telefono);
        intent.putExtra("email", email);
        intent.putExtra("tipoTelefono", tipoTelefono);
        intent.putExtra("tipoEmail", tipoEmail);
        intent.putExtra("direccion", direccion);
        intent.putExtra("fechaNacimiento", fechaNacimiento);
        startActivity(intent);
    }
}