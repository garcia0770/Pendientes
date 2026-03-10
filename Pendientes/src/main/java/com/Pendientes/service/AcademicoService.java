package com.Pendientes.service;

import com.Pendientes.model.Materia;
import com.Pendientes.model.Tarea;
import com.Pendientes.repository.MateriaRepository;
import com.Pendientes.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AcademicoService {

    @Autowired
    private MateriaRepository materiaRepo;

    @Autowired
    private TareaRepository tareaRepo;

    public List<Materia> listarTodo() {
        return materiaRepo.findAll();
    }

    public Materia guardarMateria(Materia materia) {
        return materiaRepo.save(materia);
    }

    public void eliminarMateria(Long id) {
        materiaRepo.deleteById(id);
    }

    public Materia buscarMateriaPorId(Long id) {
        return materiaRepo.findById(id).orElse(null);
    }

    // --- MÉTODOS DE TAREAS ---

    public void guardarTarea(Tarea tarea) {
        tareaRepo.save(tarea);
    }

    public Tarea buscarTareaPorId(Long id) { // ESTE ES EL QUE FALTABA
        return tareaRepo.findById(id).orElse(null);
    }

    public List<Tarea> listarTareasPorMateriaYEstado(Materia materia, String estado) {
        return tareaRepo.findByMateriaAndEstado(materia, estado);
    }
    
    public List<Tarea> listarTareasPorEstado(String estado) {
        return tareaRepo.findByEstado(estado);
    }
}