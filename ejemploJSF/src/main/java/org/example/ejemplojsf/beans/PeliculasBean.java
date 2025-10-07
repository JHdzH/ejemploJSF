package org.example.ejemplojsf.beans;


import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import org.example.ejemplojsf.modelo.Pelicula;
import org.example.ejemplojsf.servicio.ServicioPelicula;
import org.example.ejemplojsf.servicio.ServicioPeliculaImp;

import java.io.Serializable;
import java.util.List;

@Named("peliculasbean")
@SessionScoped
public class PeliculasBean implements Serializable {

    private List<Pelicula> peliculas;
    private ServicioPelicula peliServ;

    public PeliculasBean() {
        peliServ=new ServicioPeliculaImp();
        //peliculas=new ArrayList<Pelicula>();
        peliculas= peliServ.consultarPeliculas();
    }

    public List<Pelicula> getPeliculas() {
        return peliculas;
    }
}