package com.example.tp6_android_grupo10;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.text.Html;

import androidx.appcompat.app.AppCompatActivity;

import OpenHelper.OpenHelper;

public class DetalleContactoActivity extends AppCompatActivity {

    private TextView tvDetalle;
    private Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_detalle_contacto);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvDetalle = findViewById(R.id.tvDetalle);
        btnVolver = findViewById(R.id.btnVolver);

        int id = getIntent().getIntExtra("id", -1);

        OpenHelper dbHelper = new OpenHelper(this, "AgendaContactos.db", null, 1);

        Cursor cursor = dbHelper.obtenerContactoPorId(id);

        if (cursor.moveToFirst()) {

            String nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
            String apellido = cursor.getString(cursor.getColumnIndexOrThrow("apellido"));
            String telefono = cursor.getString(cursor.getColumnIndexOrThrow("telefono"));
            String tipoTelefono = cursor.getString(cursor.getColumnIndexOrThrow("tipoTelefono"));
            String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
            String tipoEmail = cursor.getString(cursor.getColumnIndexOrThrow("tipoEmail"));
            String direccion = cursor.getString(cursor.getColumnIndexOrThrow("direccion"));
            String fechaNacimiento = cursor.getString(cursor.getColumnIndexOrThrow("fechaNacimiento"));
            String estudios = cursor.getString(cursor.getColumnIndexOrThrow("estudios"));
            String intereses = cursor.getString(cursor.getColumnIndexOrThrow("intereses"));
            String recibeInfo = cursor.getString(cursor.getColumnIndexOrThrow("recibeInfo"));

            tvDetalle.setText(Html.fromHtml(
                    "<b>Nombre:</b> " + nombre +
                            "<br><br><b>Apellido:</b> " + apellido +
                            "<br><br><b>Teléfono:</b> " + telefono +
                            "<br><br><b>Tipo de Teléfono:</b> " + tipoTelefono +
                            "<br><br><b>Email:</b> " + email +
                            "<br><br><b>Tipo de Email:</b> " + tipoEmail +
                            "<br><br><b>Dirección:</b> " + direccion +
                            "<br><br><b>Fecha de nacimiento:</b> " + fechaNacimiento +
                            "<br><br><b>Estudios:</b> " + estudios +
                            "<br><br><b>Intereses:</b> " + intereses +
                            "<br><br><b>Recibe información:</b> " + recibeInfo
            ));
        }

        cursor.close();

        btnVolver.setOnClickListener(v -> finish());
    }
}