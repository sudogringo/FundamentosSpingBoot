package com.utn.tareas.service;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    @Autowired
    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public Tarea agregarTarea(String descripcion, Prioridad prioridad) {
        Tarea nuevaTarea = new Tarea(null, descripcion, false, prioridad);
        return tareaRepository.save(nuevaTarea);
    }

    public java.util.List<Tarea> getTodasLasTareas() {
        return tareaRepository.findAll();
    }

    public java.util.List<Tarea> getTareasPendientes() {
        return tareaRepository.findAll().stream()
                .filter(tarea -> !tarea.isCompletada())
                .collect(java.util.stream.Collectors.toList());
    }

    public java.util.List<Tarea> getTareasCompletadas() {
        return tareaRepository.findAll().stream()
                .filter(Tarea::isCompletada)
                .collect(java.util.stream.Collectors.toList());
    }

    public Tarea marcarTareaComoCompletada(Long id) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada"));
        tarea.setCompletada(true);
        return tareaRepository.save(tarea);
    }

    public String getEstadisticas() {
        long total = tareaRepository.findAll().size();
        long completadas = getTareasCompletadas().size();
        long pendientes = total - completadas;
        return String.format("Total: %d, Completadas: %d, Pendientes: %d", total, completadas, pendientes);
    }
}