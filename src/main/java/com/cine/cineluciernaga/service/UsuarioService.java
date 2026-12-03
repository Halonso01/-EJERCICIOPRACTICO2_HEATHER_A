/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cine.cineluciernaga.service;

import com.cine.cineluciernaga.domain.Usuario;
import java.util.List;

public interface UsuarioService {

    List<Usuario> getUsuarios();

    Usuario getUsuario(Long id);

    Usuario getUsuarioPorEmail(String email);

    void save(Usuario usuario);

    void delete(Long id);
}