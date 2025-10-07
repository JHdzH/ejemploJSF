package org.example.ejemplojsf.repositorio;

import org.example.ejemplojsf.modelo.Pelicula;

import java.util.List;

public interface RepositorioPelicula {
    List<Pelicula> getPeliculas();
    Pelicula addPelicula(Pelicula p);
    void deletePelicula(Pelicula p);
    Pelicula editPelicula(Pelicula p);
    Pelicula findPelicula(int id);
}
