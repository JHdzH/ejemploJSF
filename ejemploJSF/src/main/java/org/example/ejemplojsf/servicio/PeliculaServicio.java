package org.example.ejemplojsf.servicio;

import org.example.ejemplojsf.modelo.Pelicula;

import java.util.List;

public interface PeliculaServicio {

    List<Pelicula> consultarPeliculas();
    Pelicula agregarPelicula(Pelicula p);
    boolean borrarPelicula(Pelicula p);
    void actualizarPelicula(Pelicula p);
    Pelicula buscarPelicula(Pelicula p);
    Pelicula busvarPeliculaTitulo(String titulo);
    List<Pelicula> consultarPeliculasDuracionMayor(float duracion);
    List<Pelicula> buscarPeliculaGeneroDuracion(String genero, float duracion);
}