
package com.cine.cineluciernaga.service;

import com.cine.cineluciernaga.domain.Reserva;
import java.util.List;

public interface ReservaService {

    List<Reserva> getReservas();

    List<Reserva> getReservasPorUsuario(String email);

    Reserva getReserva(Long id);

    void save(Reserva reserva);

    void delete(Long id);

    void crearReserva(Reserva reserva);

    void cancelarReserva(Long id, String email);
}
