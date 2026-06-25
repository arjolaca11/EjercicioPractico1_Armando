/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.gym.demo.repository;

import com.gym.demo.domain.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Armando
 */


public interface ServicioRepository extends JpaRepository<Servicio, Integer> { }