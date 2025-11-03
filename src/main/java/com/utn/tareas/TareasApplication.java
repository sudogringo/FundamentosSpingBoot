package com.utn.tareas;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.service.MensajeService;
import com.utn.tareas.service.TareaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TareasApplication implements CommandLineRunner {

    private final TareaService tareaService;
    private final MensajeService mensajeService;

    public TareasApplication(TareaService tareaService, MensajeService mensajeService) {
        this.tareaService = tareaService;
        this.mensajeService = mensajeService;
    }

    public static void main(String[] args) {
        SpringApplication.run(TareasApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        mensajeService.mostrarBienvenida();

        System.out.println("\n--- Configuración Actual ---");
        tareaService.imprimirConfiguracion();

        System.out.println("\n--- Tareas Iniciales ---");
        tareaService.getTodasLasTareas().forEach(System.out::println);

        System.out.println("\n--- Agregar Nueva Tarea ---");
        tareaService.agregarTarea("Estudiar para el examen de Programación 3", Prioridad.ALTA);
        System.out.println("Tarea agregada.");

        System.out.println("\n--- Tareas Pendientes ---");
        java.util.List<Tarea> pendientes = tareaService.getTareasPendientes();
        pendientes.forEach(System.out::println);

        if (!pendientes.isEmpty()) {
            System.out.println("\n--- Marcar Tarea como Completada ---");
            Tarea tareaACompletar = pendientes.get(0);
            tareaService.marcarTareaComoCompletada(tareaACompletar.getId());
            System.out.println("Tarea completada: " + tareaACompletar.getDescripcion());
        }

        System.out.println("\n--- Estadísticas ---");
        System.out.println(tareaService.getEstadisticas());

        System.out.println("\n--- Tareas Completadas ---");
        tareaService.getTareasCompletadas().forEach(System.out::println);

        mensajeService.mostrarDespedida();
    }
}
