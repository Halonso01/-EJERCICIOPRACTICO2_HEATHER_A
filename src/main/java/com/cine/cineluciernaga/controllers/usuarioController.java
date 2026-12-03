
package com.cine.cineluciernaga.controllers;

import com.cine.cineluciernaga.domain.Usuario;
import com.cine.cineluciernaga.service.RolService;
import com.cine.cineluciernaga.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolService rolService;

    // Listar usuarios
    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("usuarios", usuarioService.getUsuarios());
        return "usuarios/listado";
    }

    // Mostrar formulario para registrar
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", rolService.getRoles());
        return "usuarios/formulario";
    }

    // Guardar usuario nuevo o editado
    @PostMapping("/guardar")
    public String guardar(
            Usuario usuario,
            RedirectAttributes redirectAttributes) {

        try {
            if (usuario.getRol() == null
                    || usuario.getRol().getId() == null) {

                redirectAttributes.addFlashAttribute(
                        "error", "Debes seleccionar un rol.");

                return "redirect:/usuarios/nuevo";
            }

            usuario.setRol(
                    rolService.getRol(usuario.getRol().getId()));

            usuarioService.save(usuario);

            redirectAttributes.addFlashAttribute(
                    "mensaje", "Usuario guardado correctamente.");

            return "redirect:/usuarios/listado";

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());

            if (usuario.getId() == null) {
                return "redirect:/usuarios/nuevo";
            }

            return "redirect:/usuarios/editar/" + usuario.getId();
        }
    }

    // Mostrar formulario para editar
    @GetMapping("/editar/{id}")
    public String editar(
            @PathVariable Long id,
            Model model) {

        Usuario usuario = usuarioService.getUsuario(id);

        if (usuario == null) {
            return "redirect:/usuarios/listado";
        }

        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolService.getRoles());

        return "usuarios/formulario";
    }

    // Desactivar usuario
    @PostMapping("/desactivar/{id}")
    public String desactivar(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        usuarioService.delete(id);

        redirectAttributes.addFlashAttribute(
                "mensaje", "Usuario desactivado correctamente.");

        return "redirect:/usuarios/listado";
    }
}
