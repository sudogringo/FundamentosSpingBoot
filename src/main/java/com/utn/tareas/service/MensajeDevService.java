package com.utn.tareas.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class MensajeDevService implements MensajeService {

    @Override
    public void mostrarBienvenida() {
        System.out.println("¡Bienvenido al gestor de tareas! [EN DESARROLLO]");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("Cerrando el gestor de tareas de desarrollo.");
        System.out.println("Sistema operativo: " + System.getProperty("os.name"));
    }
}
