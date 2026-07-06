package com.example.tp6_android_grupo10;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class ListaDeContactos extends AppCompatActivity {

    private RecyclerView rvContactos;
    private EditText etBuscar;
    private TextView tvMensajeListado;
    private ContactoAdapter adapter;
    private ArrayList<Contacto> listaContactos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.lista_de_contactos);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        FloatingActionButton fabAgregar = findViewById(R.id.fabAgregar);

        fabAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(ListaDeContactos.this, AgregarContactos.class);
            startActivity(intent);
        });

        rvContactos = findViewById(R.id.rvContactos);
        etBuscar = findViewById(R.id.etBuscar);
        tvMensajeListado = findViewById(R.id.tvMensajeListado);

        rvContactos.setLayoutManager(new LinearLayoutManager(this));

        listaContactos = obtenerContactos();

        adapter = new ContactoAdapter(listaContactos);
        rvContactos.setAdapter(adapter);

        actualizarMensajeListado(listaContactos.size());

        adapter.setOnListaFiltradaListener(cantidad -> {
            actualizarMensajeListado(cantidad);
        });

        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private ArrayList<Contacto> obtenerContactos() {
        ArrayList<Contacto> lista = new ArrayList<>();

        OpenHelper.OpenHelper dbHelper = new OpenHelper.OpenHelper(this, "AgendaContactos.db", null, 1);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("personas", null, null, null, null, null, "_ID DESC");

        if (cursor.moveToFirst()) {
            do {
                Contacto c = new Contacto();

                c.setId(cursor.getInt(cursor.getColumnIndexOrThrow("_ID")));
                c.setNombre(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
                c.setApellido(cursor.getString(cursor.getColumnIndexOrThrow("apellido")));
                c.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));

                lista.add(c);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return lista;
    }

    private void actualizarMensajeListado(int cantidad) {
        if (cantidad == 0) {
            tvMensajeListado.setVisibility(View.VISIBLE);
            rvContactos.setVisibility(View.GONE);
        } else {
            tvMensajeListado.setVisibility(View.GONE);
            rvContactos.setVisibility(View.VISIBLE);
        }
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