package com.example;

public class MuseoDeAntioquia implements EspacioCultural {

    @Override
    public void mostrarHorario() {
        System.out.println("Lugar: MUSEO DE ANTIOQUIA");
        System.out.println("Horario: De lunes a viernes desde las 10:00 AM hasta las 5:30 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return ("Requisitos: Boleta Pagada");
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Recorrer la sala y observar todas las obras de Fernando Botero");
    }
}
