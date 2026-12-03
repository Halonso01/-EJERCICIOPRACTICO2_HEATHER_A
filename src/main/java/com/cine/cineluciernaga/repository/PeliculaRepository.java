
package com.cine.cineluciernaga.repository;

import com.cine.cineluciernaga.domain.Pelicula;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {

    List<Pelicula> findByActivaTrue();

}
