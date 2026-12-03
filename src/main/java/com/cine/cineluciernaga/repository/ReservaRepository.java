
package com.cine.cineluciernaga.repository;

import com.cine.cineluciernaga.domain.Reserva;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    @Query("SELECT COALESCE(SUM(r.cantidad), 0) FROM Reserva r "
            + "WHERE r.funcion.id = :funcionId "
            + "AND r.estado = 'CONFIRMADA'")
    Long contarEntradasConfirmadas(@Param("funcionId") Long funcionId);

    List<Reserva> findByUsuarioEmail(String email);
}
