package edu.jose.rey.examendiciembreJPA.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jose.rey.examendiciembreJPA.model.entity.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario, Long> {

}
