
package com.cine.cineluciernaga.controllers;

import com.cine.cineluciernaga.domain.Pelicula;
import com.cine.cineluciernaga.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    // Listar todas las películas
    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("peliculas", peliculaService.getPeliculas());
        return "peliculas/listado";
    }

    // Mostrar cartelera pública
    @GetMapping("/cartelera")
    public String cartelera(Model model) {
        model.addAttribute("peliculas", peliculaService.getPeliculasActivas());
        return "peliculas/cartelera";
    }

    // Mostrar formulario para registrar
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("pelicula", new Pelicula());
        return "peliculas/formulario";
    }

    // Guardar película nueva
    @PostMapping("/guardar")
    public String guardar(
            Pelicula pelicula,
            RedirectAttributes redirectAttributes) {

        pelicula.setActiva(true);
        peliculaService.save(pelicula);

        redirectAttributes.addFlashAttribute(
                "mensaje", "Película guardada correctamente.");

        return "redirect:/peliculas/listado";
    }

    // Mostrar formulario para editar
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Pelicula pelicula = peliculaService.getPelicula(id);

        if (pelicula == null) {
            return "redirect:/peliculas/listado";
        }

        model.addAttribute("pelicula", pelicula);

        return "peliculas/formulario";
    }

    // Desactivar película
    @PostMapping("/desactivar/{id}")
    public String desactivar(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        peliculaService.delete(id);

        redirectAttributes.addFlashAttribute(
                "mensaje", "Película desactivada correctamente.");

        return "redirect:/peliculas/listado";
    }
}
