package com.bibliotecaDixital;

import java.time.LocalDate;

public class Revista extends RecursoDixital {
    private String issn;
    private int numero;
    private LocalDate fecha;
    
    public Revista(String titulo, String issn, int numero, LocalDate fecha) {
        super(titulo, 7); // 7 días de préstamo
        this.issn = issn;
        this.numero = numero;
        this.fecha = fecha;
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("=== REVISTA ===");
        System.out.println("Título: " + titulo);
        System.out.println("ISSN: " + issn);
        System.out.println("Número: " + numero);
        System.out.println("Data: " + fecha);
        System.out.println("Días de préstamo: " + diasEmprestimo);
        System.out.println("Estado: " + (emprestado ? "Prestado" : "Dispoñible"));
        if (emprestado) {
            System.out.println("Data de devolución: " + fechaDevolucion);
        }
        System.out.println();
    }
    
    // Getters específicos
    public String getIssn() { return issn; }
    public int getNumero() { return numero; }
    public String getFecha() { return fecha.toString(); }
}