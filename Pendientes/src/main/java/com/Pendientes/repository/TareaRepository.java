package com.Pendientes.repository;

import com.Pendientes.model.Materia;
import com.Pendientes.model.Tarea; // Importación clave
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
    
    // Busca tareas de una materia específica y un estado (PENDIENTE/COMPLETADA)
    List<Tarea> findByMateriaAndEstado(Materia materia, String estado);
    
    // Busca todas las tareas por estado para el Dashboard principal
    List<Tarea> findByEstado(String estado);
}