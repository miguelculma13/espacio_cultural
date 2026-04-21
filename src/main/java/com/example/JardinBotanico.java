package com.example;

public class JardinBotanico implements EspacioCultural {

   @Override 
   public void mostrarHorario() {
    System.out.println("Lugar: JARDIN BOTANICO");
    System.out.println("Horario: 9:00 AM - 4:30 PM");
} 
   @Override
   public String obtenerRequisitoEntrada() {
    return("Requisitos: Entrada libre (Algunos eventos requieren registro)");
   }

   @Override
   public void realizarActividadPrincipal() {
    System.out.println("Actividad: Caminando por el bosque tropical");

   }
}

