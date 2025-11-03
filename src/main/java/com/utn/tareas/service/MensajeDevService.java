package com.utn.tareas.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class MensajeDevService implements MensajeService {

    @Value("${app.nombre}")
    private String appName;

    @Value("${app.max-tareas}")
    private int maxTareas;

    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas;

    @Override
    public void mostrarBienvenida() {
        System.out.println("¡Bienvenido al gestor de tareas! [EN DESARROLLO]");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("Cerrando el gestor de tareas de desarrollo.");
        System.out.println("Sistema operativo: " + System.getProperty("os.name"));
    }

    @Override
    public void mostrarConfiguracion() {
        System.out.println("--- CONFIGURACIÓN (DEV) ---");
        System.out.println("Aplicación: " + appName);
        System.out.println("Límite de tareas: " + maxTareas);
        System.out.println("Estadísticas habilitadas: " + mostrarEstadisticas);
        System.out.println("---------------------------");
    }
}
