package edu.jose.rey.examendiciembreJPA.model.service.impl;

import java.util.ArrayList;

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
            throw new IllegalArgumentException("El usuario y el libro son obligatorios");
        }

        Usuario usuario = usuarioRepository.findById(prestamoRequestDTO.usuarioId())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        Libro libro = libroRepository.findById(prestamoRequestDTO.libroId())
                .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado"));

        Prestamo prestamo = new Prestamo(prestamoRequestDTO.fecha(), prestamoRequestDTO.dias(), usuario, libro);
        Prestamo guardado = prestamoRepository.save(prestamo);

        return guardado;
    }

}
