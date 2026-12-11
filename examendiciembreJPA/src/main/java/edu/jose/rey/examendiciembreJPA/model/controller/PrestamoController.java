package edu.jose.rey.examendiciembreJPA.model.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoRequestDTO;
import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoResponseDTO;
import edu.jose.rey.examendiciembreJPA.model.service.IServiceRepository;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    @Autowired
    IServiceRepository serviceRepository;

    @PostMapping
    public ResponseEntity<PrestamoRequestDTO> crear(@RequestBody PrestamoRequestDTO prestamoRequestDTO) {
        try {
            PrestamoRequestDTO creado = serviceRepository.crearPrestamo(prestamoRequestDTO);
            return ResponseEntity.created(null).body(creado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

}
