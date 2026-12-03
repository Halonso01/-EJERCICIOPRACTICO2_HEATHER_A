
package com.cine.cineluciernaga.serviceimpl;

import com.cine.cineluciernaga.domain.Pelicula;
import com.cine.cineluciernaga.repository.PeliculaRepository;
import com.cine.cineluciernaga.service.PeliculaService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;

    public PeliculaServiceImpl(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    @Override
    public List<Pelicula> getPeliculas() {
        return peliculaRepository.findAll();
    }

    @Override
    public List<Pelicula> getPeliculasActivas() {
        return peliculaRepository.findByActivaTrue();
    }

    @Override
    public Pelicula getPelicula(Long id) {
        return peliculaRepository.findById(id).orElse(null);
    }

    @Override
    public void save(Pelicula pelicula) {
        peliculaRepository.save(pelicula);
    }

    @Override
    public void delete(Long id) {
        Pelicula pelicula = getPelicula(id);

        if (pelicula != null) {
            pelicula.setActiva(false);
            peliculaRepository.save(pelicula);
        }
    }
}
