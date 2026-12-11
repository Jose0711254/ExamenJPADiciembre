package edu.jose.rey.examendiciembreJPA.model.service;

import java.util.List;

import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoRequestDTO;
import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoResponseDTO;

public interface IServiceRepository {

    public PrestamoRequestDTO crearPrestamo(PrestamoRequestDTO prestamoRequestDTO);

    public List<PrestamoResponseDTO> listarTodos();

    public PrestamoResponseDTO buscarPorId(Long id);

    public List<PrestamoResponseDTO> buscarPorUsuario(Long id);

    public PrestamoResponseDTO actualizar(Long id, PrestamoRequestDTO dto);

    public boolean eliminar(Long id);

}
