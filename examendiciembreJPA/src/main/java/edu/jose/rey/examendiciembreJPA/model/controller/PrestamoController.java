package edu.jose.rey.examendiciembreJPA.model.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoRequestDTO;
import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoResponseDTO;
import edu.jose.rey.examendiciembreJPA.model.service.IServiceRepository;
import org.springframework.web.bind.annotation.PutMapping;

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

    @GetMapping
    public ResponseEntity<List<PrestamoResponseDTO>> listar() {
        return ResponseEntity.ok(serviceRepository.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrestamoResponseDTO> buscarPorId(@PathVariable Long id) {
        PrestamoResponseDTO dto = serviceRepository.buscarPorId(id);

        if (dto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/usuario/{id}")
    public ResponseEntity<List<PrestamoResponseDTO>> buscarPorUsuario(@PathVariable Long id) {
        return ResponseEntity.ok(serviceRepository.buscarPorUsuario(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PrestamoResponseDTO> actualizar(@PathVariable String id, @RequestBody String entity) {

        return ResponseEntity.badRequest().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (serviceRepository.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
