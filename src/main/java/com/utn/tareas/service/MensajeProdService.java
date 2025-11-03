package com.utn.tareas.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class MensajeProdService implements MensajeService {

    @Value("${app.nombre}")
    private String appName;

    @Value("${app.max-tareas}")
    private int maxTareas;

    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas;

    @Override
    public void mostrarBienvenida() {
        System.out.println("Iniciando gestor de tareas.");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("Cerrando aplicación.");
    }

    @Override
    public void mostrarConfiguracion() {
        System.out.println("--- CONFIGURACIÓN (PROD) ---");
        System.out.println("App: " + appName);
        System.out.println("Max Tareas: " + maxTareas);
        System.out.println("Stats: " + mostrarEstadisticas);
        System.out.println("--------------------------");
    }
}