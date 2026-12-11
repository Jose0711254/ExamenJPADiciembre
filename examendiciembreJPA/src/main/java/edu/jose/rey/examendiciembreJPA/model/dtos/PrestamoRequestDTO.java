package edu.jose.rey.examendiciembreJPA.model.dtos;

import java.time.LocalDate;

public record PrestamoRequestDTO(
        Long usuarioId,
        Long libroId,
        LocalDate fecha,
        Integer dias) {
}
