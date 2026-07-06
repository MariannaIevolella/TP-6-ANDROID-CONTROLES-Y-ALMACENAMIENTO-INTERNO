package com.example.tp6_android_grupo10;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Filter;
import android.widget.Filterable;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ContactoAdapter extends RecyclerView.Adapter<ContactoAdapter.ContactoViewHolder> implements Filterable {

    private ArrayList<Contacto> listaContactos;
    private ArrayList<Contacto> listaContactosOriginal;
    private OnListaFiltradaListener listener;

    public interface OnListaFiltradaListener {
        void onResultadoFiltro(int cantidad);
    }

    public ContactoAdapter(ArrayList<Contacto> listaContactos) {
        this.listaContactos = listaContactos;
        this.listaContactosOriginal = new ArrayList<>(listaContactos);
    }

    public void setOnListaFiltradaListener(OnListaFiltradaListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ContactoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contacto, parent, false);

        return new ContactoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactoViewHolder holder, int position) {
        Contacto contacto = listaContactos.get(position);

        holder.tvContacto.setText(
                contacto.getNombre() + " " +
                        contacto.getApellido() + " - " +
                        contacto.getEmail()
        );

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetalleContactoActivity.class);
            intent.putExtra("id", contacto.getId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaContactos.size();
    }

    @Override
    public Filter getFilter() {
        return filtroContactos;
    }

    private final Filter filtroContactos = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {

            ArrayList<Contacto> listaFiltrada = new ArrayList<>();

            if (constraint == null || constraint.toString().trim().isEmpty()) {
                listaFiltrada.addAll(listaContactosOriginal);
            } else {
                String textoBuscado = constraint.toString().toLowerCase().trim();

                for (Contacto contacto : listaContactosOriginal) {
                    String nombre = contacto.getNombre() != null ? contacto.getNombre().toLowerCase() : "";
                    String apellido = contacto.getApellido() != null ? contacto.getApellido().toLowerCase() : "";
                    String email = contacto.getEmail() != null ? contacto.getEmail().toLowerCase() : "";

                    if (nombre.contains(textoBuscado)
                            || apellido.contains(textoBuscado)
                            || email.contains(textoBuscado)) {
                        listaFiltrada.add(contacto);
                    }
                }
            }

            FilterResults resultados = new FilterResults();
            resultados.values = listaFiltrada;
            return resultados;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            listaContactos.clear();
            listaContactos.addAll((ArrayList<Contacto>) results.values);
            notifyDataSetChanged();

            if (listener != null) {
                listener.onResultadoFiltro(listaContactos.size());
            }
        }
    };

    public class ContactoViewHolder extends RecyclerView.ViewHolder {
        TextView tvContacto;

        public ContactoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvContacto = itemView.findViewById(R.id.tvContacto);
        }
    }
}