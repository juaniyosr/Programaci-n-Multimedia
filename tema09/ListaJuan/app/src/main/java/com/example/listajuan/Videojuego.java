package com.example.listajuan;

public class Videojuego {

    private int id;
    private String titulo;
    private String plataforma;
    private String imagen;

    public Videojuego(int id, String titulo, String plataforma, String imagen) {
        this.id = id;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.imagen = imagen;
    }

    public int getId() {
        return id;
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