package com.utn.tareas.repository;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TareaRepository {

    private final List<Tarea> tareas = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    @PostConstruct
    public void init() {
        // Initialize with 3-5 example tasks
        save(new Tarea(null, "Hacer las compras", false, Prioridad.MEDIA));
        save(new Tarea(null, "Preparar la presentación", false, Prioridad.ALTA));
        save(new Tarea(null, "Llamar al dentista", true, Prioridad.BAJA));
        save(new Tarea(null, "Lavar el auto", false, Prioridad.MEDIA));
    }

    public List<Tarea> findAll() {
        return new ArrayList<>(tareas);
    }

    public Optional<Tarea> findById(Long id) {
        return tareas.stream()
                .filter(tarea -> tarea.getId().equals(id))
                .findFirst();
    }

    public Tarea save(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(idCounter.incrementAndGet());
            tareas.add(tarea);
        } else {
            findById(tarea.getId()).ifPresent(t -> {
                t.setDescripcion(tarea.getDescripcion());
                t.setCompletada(tarea.isCompletada());
                t.setPrioridad(tarea.getPrioridad());
            });
        }
        return tarea;
    }

    public void deleteById(Long id) {
        tareas.removeIf(tarea -> tarea.getId().equals(id));
    }
}
