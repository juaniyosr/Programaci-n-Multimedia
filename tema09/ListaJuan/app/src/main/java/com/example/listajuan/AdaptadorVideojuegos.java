package com.example.listajuan;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

import android.content.Intent;


public class AdaptadorVideojuegos
        extends RecyclerView.Adapter<AdaptadorVideojuegos.ViewHolder> {

    // La lista de datos que va a pintar
    private final ArrayList<Videojuego> videojuegos;

    public AdaptadorVideojuegos(ArrayList<Videojuego> videojuegos) {
        this.videojuegos = videojuegos;
    }

    // El ViewHolder guarda las vistas de UNA fila
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImagen;
        TextView tvTitulo;
        TextView tvSubtitulo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImagen = itemView.findViewById(R.id.ivImagen);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvSubtitulo = itemView.findViewById(R.id.tvSubtitulo);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View fila = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.fila_videojuego, parent, false);
        return new ViewHolder(fila);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Videojuego videojuego = videojuegos.get(position);
        holder.tvTitulo.setText(videojuego.getTitulo());
        holder.tvSubtitulo.setText(videojuego.getPlataforma());
        Glide.with(holder.itemView)
                .load(videojuego.getImagen())
                .into(holder.ivImagen);

        // Al tocar la fila, abrimos el detalle
        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(), DetalleActivity.class);

            intent.putExtra(
                    DetalleActivity.EXTRA_ID, videojuego.getId());

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return videojuegos.size();
    }
}
