
package com.cine.cineluciernaga.controllers;

import com.cine.cineluciernaga.domain.Funcion;
import com.cine.cineluciernaga.service.FuncionService;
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
@RequestMapping("/funciones")
public class FuncionController {

    @Autowired
    private FuncionService funcionService;

    @Autowired
    private PeliculaService peliculaService;

    // Listar todas las funciones
    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("funciones", funcionService.getFunciones());
        return "funciones/listadofunciones";
    }

    // Mostrar formulario para registrar
    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("funcion", new Funcion());
        model.addAttribute("peliculas", peliculaService.getPeliculasActivas());
        return "funciones/formulariofunciones";
    }

    // Guardar función nueva o editada
    @PostMapping("/guardar")
    public String guardar(
            Funcion funcion,
            RedirectAttributes redirectAttributes) {

        if (funcion.getPelicula() == null
                || funcion.getPelicula().getId() == null) {

            redirectAttributes.addFlashAttribute(
                    "error", "Debes seleccionar una película.");

            return "redirect:/funciones/nueva";
        }

        funcion.setPelicula(
                peliculaService.getPelicula(funcion.getPelicula().getId()));

        funcion.setActiva(true);

        funcionService.save(funcion);

        redirectAttributes.addFlashAttribute(
                "mensaje", "Función guardada correctamente.");

        return "redirect:/funciones/listado";
    }

    // Mostrar formulario para editar
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Funcion funcion = funcionService.getFuncion(id);

        if (funcion == null) {
            return "redirect:/funciones/listado";
        }

        model.addAttribute("funcion", funcion);
        model.addAttribute("peliculas", peliculaService.getPeliculasActivas());

        return "funciones/formulariofunciones";
    }

    // Desactivar función
    @PostMapping("/desactivar/{id}")
    public String desactivar(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        funcionService.delete(id);

        redirectAttributes.addFlashAttribute(
                "mensaje", "Función desactivada correctamente.");

        return "redirect:/funciones/listado";
    }
}
