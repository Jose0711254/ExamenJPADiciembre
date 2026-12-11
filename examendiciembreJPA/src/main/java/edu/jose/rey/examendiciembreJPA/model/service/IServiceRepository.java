package edu.jose.rey.examendiciembreJPA.model.service;

import org.springframework.http.ResponseEntity;

import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoRequestDTO;

public interface IServiceRepository {

    public PrestamoRequestDTO crearPrestamo(PrestamoRequestDTO prestamoRequestDTO);

}
