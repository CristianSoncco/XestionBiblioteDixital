package com.bibliotecaDixital;

import java.time.LocalDate;

// PASO 2: Clase base RecursoDixital (Herencia)
public abstract class RecursoDixital implements Emprestimo {
    protected String titulo;
    protected boolean emprestado;
    protected LocalDate fechaEmprestimo;
    protected LocalDate fechaDevolucion;
    protected int diasEmprestimo;
    
    public RecursoDixital(String titulo, int diasEmprestimo) {
        this.titulo = titulo;
        this.diasEmprestimo = diasEmprestimo;
        this.emprestado = false;
    }
    
    // Método abstracto para polimorfismo
    public abstract void mostrarInformacion();
    
    // Implementación común de la interfaz Emprestimo
    @Override
    public void emprestar() {
        if (!emprestado) {
            emprestado = true;
            fechaEmprestimo = LocalDate.now();
            fechaDevolucion = fechaEmprestimo.plusDays(diasEmprestimo);
            System.out.println("Recurso '" + titulo + "' prestado correctamente.");
            System.out.println("Data de devolución: " + fechaDevolucion);
        } else {
            System.out.println("O recurso '" + titulo + "' xa está prestado.");
        }
    }
    
    @Override
    public void retornar() {
        if (emprestado) {
            emprestado = false;
            fechaEmprestimo = null;
            fechaDevolucion = null;
            System.out.println("Recurso '" + titulo + "' devolto correctamente.");
        } else {
            System.out.println("O recurso '" + titulo + "' non estaba prestado.");
        }
    }
    
    @Override
    public boolean estaEmprestado() {
        return emprestado;
    }
    
    @Override
    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }
    
    // Getters
    public String getTitulo() {
        return titulo;
    }
    
    public int getDiasEmprestimo() {
        return diasEmprestimo;
    }
}
