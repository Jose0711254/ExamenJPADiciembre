package edu.jose.rey.examendiciembreJPA.model.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoRequestDTO;
import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoResponseDTO;

public interface IServiceRepository {

    public PrestamoRequestDTO crearPrestamo(PrestamoRequestDTO prestamoRequestDTO);

    public List<PrestamoResponseDTO> listarTodos();

}
