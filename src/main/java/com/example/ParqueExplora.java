package com.example;

public class ParqueExplora implements EspacioCultural {
    @Override
    public void mostrarHorario() {
        System.out.println("Lugar: PARQUE EXPLORA");
        System.out.println("Horario: lunes a viernes de 8:30 AM a 5:30 PM");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return ("Requisitos: Documento de identidad y boleta de entrada");
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Botánica musical");
    }
}

