package edu.jose.rey.examendiciembreJPA.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jose.rey.examendiciembreJPA.model.entity.Libro;

public interface ILibroRepository extends JpaRepository<Libro, Long> {

}
