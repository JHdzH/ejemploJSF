package org.example.ejemplojsf.servicio;

import org.example.ejemplojsf.modelo.Pelicula;

import java.util.List;

public interface ServicioPelicula {

    List<Pelicula> consultarPeliculas();
    Pelicula agregarPelicula(Pelicula p);
    boolean borrarPelicula(Pelicula p);
    void actualizarPelicula(Pelicula p);
    Pelicula buscarPelicula(Pelicula p);

}