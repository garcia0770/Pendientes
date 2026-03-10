package com.Pendientes.controller;

import com.Pendientes.model.Materia;
import com.Pendientes.model.Tarea;
import com.Pendientes.service.AcademicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
public class HomeController {

    @Autowired
    private AcademicoService academicoService;

    // --- VISTA PRINCIPAL (DASHBOARD) ---
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("materias", academicoService.listarTodo());
        model.addAttribute("tareasPendientes", academicoService.listarTareasPorEstado("PENDIENTE"));
        model.addAttribute("tareasEnProceso", academicoService.listarTareasPorEstado("EN_PROCESO"));
        model.addAttribute("tareasFinalizadas", academicoService.listarTareasPorEstado("FINALIZADA"));
        return "index"; 
    }

    // --- GESTIÓN DE MATERIAS ---
    @GetMapping("/materia/detalle/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Materia materia = academicoService.buscarMateriaPorId(id);
        if (materia == null) return "redirect:/";
        
        model.addAttribute("materia", materia);
        
        // CORRECCIÓN: Nombres de atributos sincronizados con el th:each del HTML
        model.addAttribute("tareasPendientes", academicoService.listarTareasPorMateriaYEstado(materia, "PENDIENTE"));
        model.addAttribute("tareasEnProceso", academicoService.listarTareasPorMateriaYEstado(materia, "EN_PROCESO"));
        model.addAttribute("completadas", academicoService.listarTareasPorMateriaYEstado(materia, "FINALIZADA"));
        
        return "DetalleMateria"; 
    }

    @PostMapping("/materia/actualizar-notas")
    public String actualizarNotas(@RequestParam("materiaId") Long id, 
                                  @RequestParam("notas") String notas) {
        Materia materia = academicoService.buscarMateriaPorId(id);
        if (materia != null) {
            materia.setNotas(notas);
            academicoService.guardarMateria(materia);
        }
        return "redirect:/materia/detalle/" + id;
    }

    @GetMapping("/gestion-materias")
    public String vistaMaterias(Model model) {
        model.addAttribute("materias", academicoService.listarTodo());
        model.addAttribute("nuevaMateria", new Materia()); 
        return "VistaMaterias";
    }

    @PostMapping("/materia/guardar")
    public String guardarMateria(@ModelAttribute Materia materia) {
        academicoService.guardarMateria(materia);
        return "redirect:/gestion-materias";
    }

    @GetMapping("/materia/eliminar/{id}")
    public String eliminarMateria(@PathVariable Long id) {
        academicoService.eliminarMateria(id);
        return "redirect:/gestion-materias";
    }

    // --- GESTIÓN DE TAREAS ---
    @PostMapping("/tarea/guardar/principal")
    public String guardarTareaDesdeIndex(@RequestParam("titulo") String titulo,
                                         @RequestParam("descripcion") String descripcion,
                                         @RequestParam("prioridad") String prioridad,
                                         @RequestParam("fechaEntrega") String fechaEntrega,
                                         @RequestParam("materiaId") Long materiaId) {
        
        Materia materia = academicoService.buscarMateriaPorId(materiaId);
        if (materia != null) {
            Tarea nuevaTarea = new Tarea();
            nuevaTarea.setTitulo(titulo);
            nuevaTarea.setDescripcion(descripcion);
            nuevaTarea.setPrioridad(prioridad);
            if (fechaEntrega != null && !fechaEntrega.isEmpty()) {
                nuevaTarea.setFechaEntrega(LocalDate.parse(fechaEntrega));
            }
            nuevaTarea.setMateria(materia);
            nuevaTarea.setEstado("PENDIENTE");
            nuevaTarea.setPorcentajeProgreso(0);
            academicoService.guardarTarea(nuevaTarea);
        }
        return "redirect:/";
    }

    @GetMapping("/tarea/detalle/{id}")
    public String verDetalleTarea(@PathVariable Long id, Model model) {
        Tarea tarea = academicoService.buscarTareaPorId(id);
        if (tarea == null) return "redirect:/";
        model.addAttribute("tarea", tarea);
        return "DetalleTarea"; 
    }

    @PostMapping("/tarea/actualizar")
    public String actualizarTarea(@RequestParam("id") Long id,
                                  @RequestParam("descripcion") String descripcion,
                                  @RequestParam("estado") String estado,
                                  @RequestParam("porcentajeProgreso") int porcentajeProgreso) {
        Tarea tarea = academicoService.buscarTareaPorId(id);
        if (tarea != null) {
            tarea.setDescripcion(descripcion);
            tarea.setEstado(estado);
            tarea.setPorcentajeProgreso(porcentajeProgreso);
            academicoService.guardarTarea(tarea);
        }
        return "redirect:/";
    }
}