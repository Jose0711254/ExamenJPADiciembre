package edu.jose.rey.examendiciembreJPA.model.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoRequestDTO;
import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoResponseDTO;
import edu.jose.rey.examendiciembreJPA.model.entity.Prestamo;
import edu.jose.rey.examendiciembreJPA.model.repository.ILibroRepository;
import edu.jose.rey.examendiciembreJPA.model.repository.IPrestamoRepository;
import edu.jose.rey.examendiciembreJPA.model.repository.IUsuarioRepository;
import edu.jose.rey.examendiciembreJPA.model.service.IServiceRepository;

@Service
public class ServiceImpl implements IServiceRepository {
    @Autowired
    IPrestamoRepository prestamoRepository;

    @Autowired
    ILibroRepository libroRepository;

    @Autowired
    IUsuarioRepository usuarioRepository;

    @Override
    @Transactional
    public PrestamoRequestDTO crearPrestamo(PrestamoRequestDTO prestamoRequestDTO) {
        if (prestamoRequestDTO != null) {
            throw new IllegalArgumentException("404");
        }

        /*
         * Esta primera linea no me va y no entiendo porque, comento el codigo para que
         * no vaya mal
         * 
         * 
         * 
         * 
         * Usuario usuario = usuarioRepository.findById(prestamoRequestDTO.usuarioId()){
         * throw new IllegalArgumentException("404");
         * }
         * 
         * 
         * Libro libro = libroRepository.findById(prestamoRequestDTO.libroId());{
         * throw new IllegalArgumentException("404");
         * }
         */

        return new PrestamoRequestDTO(prestamoRequestDTO.usuarioId(), prestamoRequestDTO.libroId(),
                prestamoRequestDTO.fecha(), prestamoRequestDTO.dias());
    }

    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> listarTodos() {

        List<Prestamo> prestamos = prestamoRepository.findAll();
        List<PrestamoResponseDTO> listaDTO = new ArrayList<>();

        for (Prestamo p : prestamos) {
            listaDTO.add(new PrestamoResponseDTO(p.getId(), p.getUsuario().getNombre(), p.getLibro().getTitulo(),
                    p.getFecha(), p.getDias()));
        }

        return listaDTO;
    }

    @Override
    @Transactional(readOnly = true)
    public PrestamoResponseDTO buscarPorId(Long id) {
        Prestamo p = prestamoRepository.findById(id).orElse(null);

        if (p == null) {
            return null;
        }

        return new PrestamoResponseDTO(
                p.getId(),
                p.getUsuario().getNombre(),
                p.getLibro().getTitulo(),
                p.getFecha(),
                p.getDias());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> buscarPorUsuario(Long id) {
        List<Prestamo> prestamos = prestamoRepository.findByUsuarioId(id);
        List<PrestamoResponseDTO> listaDTO = new ArrayList<>();

        for (Prestamo p : prestamos) {
            PrestamoResponseDTO dto = new PrestamoResponseDTO(
                    p.getId(),
                    p.getUsuario().getNombre(),
                    p.getLibro().getTitulo(),
                    p.getFecha(),
                    p.getDias());
            listaDTO.add(dto);
        }

        return listaDTO;
    }

    @Override
    public PrestamoResponseDTO actualizar(Long id, PrestamoRequestDTO dto) {
        return null;
    }

    @Override
    public boolean eliminar(Long id) {
        if (prestamoRepository.existsById(id)) {
            prestamoRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("404");
        }
        return false;
    }

}