
package com.cine.cineluciernaga.serviceimpl;

import com.cine.cineluciernaga.domain.Funcion;
import com.cine.cineluciernaga.repository.FuncionRepository;
import com.cine.cineluciernaga.service.FuncionService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FuncionServiceImpl implements FuncionService {

    private final FuncionRepository funcionRepository;

    public FuncionServiceImpl(FuncionRepository funcionRepository) {
        this.funcionRepository = funcionRepository;
    }

    @Override
    public List<Funcion> getFunciones() {
        return funcionRepository.findAll();
    }

    @Override
    public Funcion getFuncion(Long id) {
        return funcionRepository.findById(id).orElse(null);
    }

    @Override
    public void save(Funcion funcion) {
        funcionRepository.save(funcion);
    }

    @Override
    public void delete(Long id) {

        Funcion funcion = getFuncion(id);

        if (funcion != null) {
            funcion.setActiva(false);
            funcionRepository.save(funcion);
        }
    }
}
