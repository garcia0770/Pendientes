package com.Pendientes.repository;

import com.Pendientes.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Long> {
    // Aquí Spring ya nos regala métodos como save(), findAll(), delete(), etc.
}