/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.gym.demo.service;

import com.gym.demo.domain.Categoria;
import java.util.List;

/**
 *
 * @author Armando
 */


public interface CategoriaService {
    List<Categoria> listarTodas();
    Categoria buscarPorId(Integer id);
    void guardar(Categoria categoria);
    void eliminar(Integer id);
}