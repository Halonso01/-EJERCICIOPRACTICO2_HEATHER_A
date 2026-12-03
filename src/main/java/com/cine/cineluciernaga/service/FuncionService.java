/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cine.cineluciernaga.service;

import com.cine.cineluciernaga.domain.Funcion;
import java.util.List;

public interface FuncionService {

    List<Funcion> getFunciones();

    Funcion getFuncion(Long id);

    void save(Funcion funcion);

    void delete(Long id);
}