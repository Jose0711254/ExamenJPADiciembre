package edu.jose.rey.examendiciembreJPA.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jose.rey.examendiciembreJPA.model.entity.Prestamo;

public interface IPrestamoRepository extends JpaRepository<Prestamo, Long> {

    List<Prestamo> findByUsuarioId(Long usuarioId);

}
