package com.utn.tareas.service;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    @Value("${app.nombre}")
    private String appName;

    @Value("${app.max-tareas}")
    private int maxTareas;

    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas;

    @Autowired
    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public Tarea agregarTarea(String descripcion, Prioridad prioridad) {
        if (tareaRepository.findAll().size() >= maxTareas) {
            throw new IllegalStateException("Se ha alcanzado el número máximo de tareas");
        }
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
        if (!mostrarEstadisticas) {
            return "Las estadísticas están deshabilitadas";
        }
        long total = tareaRepository.findAll().size();
        long completadas = getTareasCompletadas().size();
        long pendientes = total - completadas;
        return String.format("Total: %d, Completadas: %d, Pendientes: %d", total, completadas, pendientes);
    }

    public void imprimirConfiguracion() {
        System.out.println("Nombre de la aplicación: " + appName);
        System.out.println("Máximo de tareas: " + maxTareas);
        System.out.println("Mostrar estadísticas: " + mostrarEstadisticas);
    }
}