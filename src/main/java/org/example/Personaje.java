package org.example;

public class Personaje {
    private String nom;
    private int dinero;

    public Personaje(String nom, int dinero) {
        this.nom = nom;
        this.dinero = dinero;
    }

    // Nuevo método
    public void cambiarNombre(String nuevoNombre) {
        this.nom = nuevoNombre;
    }

    public void mostrarInfo() {
        System.out.println(nom + " tiene " + dinero + "$.");
    }

    public static void main(String[] args) {
        Personaje jugador = new Personaje("Trevor", 500);
        jugador.mostrarInfo();

        jugador.cambiarNombre("Michael");
        jugador.mostrarInfo();
    }
}