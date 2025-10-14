package org.example.ejemplojsf.servicio;

import org.example.ejemplojsf.modelo.Pelicula;
import org.example.ejemplojsf.repositorio.RepositorioPelicula;
import org.example.ejemplojsf.repositorio.RepositorioPeliculaImp;

import java.util.List;

public class PeliculaServicioImp implements PeliculaServicio {

    public RepositorioPelicula repoPelicula;

    public PeliculaServicioImp() {
        repoPelicula = new RepositorioPeliculaImp();
    }


    @Override
    public List<Pelicula> consultarPeliculas() {
        return repoPelicula.getPeliculas();
    }

    @Override
    public Pelicula agregarPelicula(Pelicula p) {
        return repoPelicula.addPelicula(p);
    }

    @Override
    public boolean borrarPelicula(Pelicula p) {
        return  repoPelicula.deletePelicula(p);
    }

    @Override
    public void actualizarPelicula(Pelicula p) {
        repoPelicula.updatePelicula(p);
    }

    @Override
    public Pelicula buscarPelicula(Pelicula p) {
        return repoPelicula.searchPelicula(p);
    }

    @Override
    public Pelicula busvarPeliculaTitulo(String titulo) {
        return repoPelicula.searchPeliculaTitulo(titulo);
    }

    @Override
    public List<Pelicula> consultarPeliculasDuracionMayor(float duracion) {
        return repoPelicula.searchPeliculasDuracionCriteria(duracion);
    }

    @Override
    public List<Pelicula> buscarPeliculaGeneroDuracion(String genero, float duracion) {
        return repoPelicula.searchGenerDuration(genero, duracion);
    }


}