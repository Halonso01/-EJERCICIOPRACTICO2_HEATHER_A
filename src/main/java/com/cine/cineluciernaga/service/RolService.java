/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cine.cineluciernaga.service;

import com.cine.cineluciernaga.domain.Rol;
import java.util.List;

public interface RolService {

    List<Rol> getRoles();

    Rol getRol(Long id);

    void save(Rol rol);

    void delete(Long id);
}