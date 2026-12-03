
package com.cine.cineluciernaga.controllers;

import com.cine.cineluciernaga.domain.Reserva;
import com.cine.cineluciernaga.repository.UsuarioRepository;
import com.cine.cineluciernaga.service.FuncionService;
import com.cine.cineluciernaga.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private FuncionService funcionService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("reservas", reservaService.getReservas());
        return "reservas/listadoreservas";
    }

    @GetMapping("/mis-reservas")
    public String misReservas(Authentication authentication, Model model) {
        model.addAttribute("reservas",
                reservaService.getReservasPorUsuario(authentication.getName()));

        return "reservas/misreservas";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("funciones", funcionService.getFunciones());
        return "reservas/nueva";
    }

    @PostMapping("/crear")
    public String crear(
            @RequestParam Long funcionId,
            @RequestParam Short cantidad,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            Reserva reserva = new Reserva();

            reserva.setFuncion(funcionService.getFuncion(funcionId));

            reserva.setUsuario(
                    usuarioRepository.findByEmail(authentication.getName())
                            .orElseThrow());

            reserva.setCantidad(cantidad);

            reservaService.crearReserva(reserva);

            redirectAttributes.addFlashAttribute(
                    "mensaje", "Reserva creada correctamente.");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/reservas/nueva";
        }

        return "redirect:/reservas/mis-reservas";
    }

    @PostMapping("/cancelar")
    public String cancelar(
            @RequestParam Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            reservaService.cancelarReserva(id, authentication.getName());

            redirectAttributes.addFlashAttribute(
                    "mensaje", "Reserva cancelada correctamente.");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/reservas/mis-reservas";
    }
}
