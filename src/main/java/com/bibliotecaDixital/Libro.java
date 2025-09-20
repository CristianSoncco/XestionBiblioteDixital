package com.bibliotecaDixital;

public class Libro extends RecursoDixital {
    private String isbn;
    private String autor;
    private String editorial;
    
    public Libro(String titulo, String isbn, String autor, String editorial) {
        super(titulo, 21); // 21 días de préstamo
        this.isbn = isbn;
        this.autor = autor;
        this.editorial = editorial;
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("=== LIBRO ===");
        System.out.println("Título: " + titulo);
        System.out.println("ISBN: " + isbn);
        System.out.println("Autor: " + autor);
        System.out.println("Editorial: " + editorial);
        System.out.println("Días de préstamo: " + diasEmprestimo);
        System.out.println("Estado: " + (emprestado ? "Prestado" : "Dispoñible"));
        if (emprestado) {
            System.out.println("Data de devolución: " + fechaDevolucion);
        }
        System.out.println();
    }
    
    // Getters específicos
    public String getIsbn() { return isbn; }
    public String getAutor() { return autor; }
    public String getEditorial() { return editorial; }
}