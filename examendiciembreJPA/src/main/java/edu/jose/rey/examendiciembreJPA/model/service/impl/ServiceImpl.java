package edu.jose.rey.examendiciembreJPA.model.service.impl;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.jose.rey.examendiciembreJPA.model.dtos.PrestamoRequestDTO;
import edu.jose.rey.examendiciembreJPA.model.entity.Libro;
import edu.jose.rey.examendiciembreJPA.model.entity.Prestamo;
import edu.jose.rey.examendiciembreJPA.model.entity.Usuario;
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

}
