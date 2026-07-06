package com.example.tp6_android_grupo10;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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

      spTipoTelefono = findViewById(R.id.spTipoTelefono);
      spTipoEmail = findViewById(R.id.spTipoEmail);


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

    public void validaciones(){

        boolean estado = true;
        etNombre.setError(null);
        etApellido.setError(null);
        etTelefono.setError(null);
        etEmail.setError(null);
        etDireccion.setError(null);
        etFechaNacimiento.setError(null);

        if (etNombre.getText().toString().isEmpty()) {
            etNombre.setError("Campo requerido");
            estado = false;
        } else {
            if (etNombre.getText().toString().length() < 3) {
                etNombre.setError("Mínimo 3 caracteres");
                estado = false;
            } else if (!etNombre.getText().toString().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                etNombre.setError("El nombre solo puede contener letras");
                estado = false;
            }
        }
        if (etApellido.getText().toString().isEmpty()) {
            etApellido.setError("Campo requerido");
            estado = false;
        } else {
            if (etApellido.getText().toString().length() < 3) {
                etApellido.setError("Mínimo 3 caracteres");
                estado = false;
            } else if (!etApellido.getText().toString().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                etApellido.setError("El apellido solo puede contener letras");
                estado = false;
            }
        }
        if(etEmail.getText().toString().isEmpty())
        {

            etEmail.setError("Campo requerido");
            estado= false;

        }
        else
        {
            if(!Patterns.EMAIL_ADDRESS.matcher(etEmail.getText().toString()).matches())
            {
                etEmail.setError("Email inválido");
                estado= false;
            }

        }
        // Este patrón busca: 2 dígitos / 2 dígitos / 4 dígitos
        Pattern formatoFecha = Pattern.compile("^[0-9]{2}/[0-9]{2}/[0-9]{4}$");
        if(etFechaNacimiento.getText().toString().isEmpty())
        {

            etFechaNacimiento.setError("Campo requerido");
            estado= false;

        }
        else {
            if (!formatoFecha.matcher(etFechaNacimiento.getText().toString()).matches()) {
                etFechaNacimiento.setError("Formato inválido (DD/MM/AAAA)");
                estado = false;
            }
        }
        if(etDireccion.getText().toString().isEmpty())
        {

            etDireccion.setError("Campo requerido");
            estado= false;

        }
        else
        {
            if(etDireccion.getText().toString().length()<3){
                etDireccion.setError("minimo 3 caracteres");
                estado= false;
            }
        }



    }
    public void eventoBoton(View view) {
        String nombre= etNombre.getText().toString();
        String apellido= etApellido.getText().toString();
        String telefono= etTelefono.getText().toString();
        String email= etEmail.getText().toString();
        String direccion= etDireccion.getText().toString();
        String fechaNacimiento= etFechaNacimiento.getText().toString();
        String tipoTelefono = spTipoTelefono.getSelectedItem().toString();
        String tipoEmail = spTipoEmail.getSelectedItem().toString();

    }
}