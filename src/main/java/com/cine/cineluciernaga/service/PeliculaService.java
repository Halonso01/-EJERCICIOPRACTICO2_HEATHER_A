
package com.cine.cineluciernaga.service;

import com.cine.cineluciernaga.domain.Pelicula;
import java.util.List;

public interface PeliculaService {

    List<Pelicula> getPeliculas();

    List<Pelicula> getPeliculasActivas();

    Pelicula getPelicula(Long id);

    void save(Pelicula pelicula);

    void delete(Long id);
}
