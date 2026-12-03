
package com.cine.cineluciernaga.serviceimpl;

import com.cine.cineluciernaga.domain.Funcion;
import com.cine.cineluciernaga.domain.Reserva;
import com.cine.cineluciernaga.repository.FuncionRepository;
import com.cine.cineluciernaga.repository.ReservaRepository;
import com.cine.cineluciernaga.service.ReservaService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository reservaRepository;
    private final FuncionRepository funcionRepository;

    public ReservaServiceImpl(
            ReservaRepository reservaRepository,
            FuncionRepository funcionRepository) {
        this.reservaRepository = reservaRepository;
        this.funcionRepository = funcionRepository;
    }

    @Override
    public List<Reserva> getReservas() {
        return reservaRepository.findAll();
    }

    @Override
    public List<Reserva> getReservasPorUsuario(String email) {
        return reservaRepository.findByUsuarioEmail(email);
    }

    @Override
    public Reserva getReserva(Long id) {
        return reservaRepository.findById(id).orElse(null);
    }

    @Override
    public void save(Reserva reserva) {
        reservaRepository.save(reserva);
    }

    @Override
    public void delete(Long id) {
        reservaRepository.deleteById(id);
    }

    // Crear una reserva
    @Override
    @Transactional
    public void crearReserva(Reserva reserva) {

        if (reserva.getFuncion() == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar una función.");
        }

        if (reserva.getCantidad() == null || reserva.getCantidad() <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que cero.");
        }

        Funcion funcion = funcionRepository
                .buscarFuncionConBloqueo(reserva.getFuncion().getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "La función no existe."));

        if (!funcion.isActiva()) {
            throw new IllegalArgumentException(
                    "La función no está disponible.");
        }

        if (!funcion.getFechaHora().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "La función ya comenzó.");
        }

        Long entradasReservadas = reservaRepository
                .contarEntradasConfirmadas(funcion.getId());

        int disponibles = funcion.getCapacidad()
                - entradasReservadas.intValue();

        if (reserva.getCantidad() > disponibles) {
            throw new IllegalArgumentException(
                    "No hay suficientes entradas disponibles. Entradas restantes: "
                    + disponibles);
        }

        reserva.setFuncion(funcion);
        reserva.setEstado("CONFIRMADA");
        reserva.setFechaCreacion(LocalDateTime.now());

        reservaRepository.save(reserva);
    }

    // Cancelar una reserva
    @Override
    @Transactional
    public void cancelarReserva(Long id, String email) {

        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La reserva no existe."));

        if (!reserva.getUsuario().getEmail().equals(email)) {
            throw new IllegalArgumentException(
                    "No puedes cancelar una reserva que no te pertenece.");
        }

        if (!reserva.getEstado().equals("CONFIRMADA")) {
            throw new IllegalArgumentException(
                    "Esta reserva ya está cancelada.");
        }

        Funcion funcion = funcionRepository
                .buscarFuncionConBloqueo(reserva.getFuncion().getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "La función no existe."));

        if (!funcion.getFechaHora().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "No puedes cancelar una función que ya comenzó.");
        }

        reserva.setEstado("CANCELADA");

        reservaRepository.save(reserva);
    }
}


