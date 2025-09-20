package com.bibliotecaDixital;

public class Audiolibro extends RecursoDixital {
    private int duracion; // en minutos
    private String narrador;
    
    public Audiolibro(String titulo, int duracion, String narrador) {
        super(titulo, 3); // 3 días de préstamo
        this.duracion = duracion;
        this.narrador = narrador;
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("=== AUDIOLIBRO ===");
        System.out.println("Título: " + titulo);
        System.out.println("Duración: " + duracion + " minutos");
        System.out.println("Narrador: " + narrador);
        System.out.println("Días de préstamo: " + diasEmprestimo);
        System.out.println("Estado: " + (emprestado ? "Prestado" : "Dispoñible"));
        if (emprestado) {
            System.out.println("Data de devolución: " + fechaDevolucion);
        }
        System.out.println();
    }
    
    // Getters específicos
    public int getDuracion() { return duracion; }
    public String getNarrador() { return narrador; }
}