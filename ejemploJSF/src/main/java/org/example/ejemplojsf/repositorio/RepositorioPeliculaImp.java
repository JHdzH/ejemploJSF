package org.example.ejemplojsf.repositorio;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import org.example.ejemplojsf.modelo.Pelicula;

import java.util.List;

public class RepositorioPeliculaImp {
    protected EntityManager em;

    public ClassLoaderRepository(){
        em=new EntityManagerFactory().createEntityManager();
    }

    public List<Pelicula> getPeliculas(){
        TypedQuery query = em.createQuery("select p from Pelicula p", Pelicula.class);
        return query.getResultList();
    }
}

