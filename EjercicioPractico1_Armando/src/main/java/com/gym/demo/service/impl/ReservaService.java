/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.gym.demo.service;

import com.gym.demo.domain.Reserva;
import java.util.List;
/**
 *
 * @author Armando
 */


public interface ReservaService {
    List<Reserva> listarTodas();
    Reserva buscarPorId(Integer id);
    void guardar(Reserva reserva);
    void eliminar(Integer id);
}