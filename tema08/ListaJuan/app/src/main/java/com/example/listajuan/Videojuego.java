package com.example.listajuan;

public class Videojuego {

    private String titulo;
    private String plataforma;
    private String imagen; // la URL de la imagen

    public Videojuego(String titulo, String plataforma, String imagen) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.imagen = imagen;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public String getImagen() {
        return imagen;
    }
}