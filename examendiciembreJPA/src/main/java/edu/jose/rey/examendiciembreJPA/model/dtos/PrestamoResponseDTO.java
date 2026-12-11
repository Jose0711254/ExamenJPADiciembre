package edu.jose.rey.examendiciembreJPA.model.dtos;

import java.time.LocalDate;

public record PrestamoResponseDTO(
        Long id,
        String nombreUsuario,
        String tituloLibro,
        LocalDate fecha,
        Integer dias) {
}
