/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.gym.demo.service;

import com.gym.demo.domain.Servicio;
import java.util.List;

/**
 *
 * @author Armando
 */


public interface ServicioService {
    List<Servicio> listarTodos();
    Servicio buscarPorId(Integer id);
    void guardar(Servicio servicio);
    void eliminar(Integer id);
}
