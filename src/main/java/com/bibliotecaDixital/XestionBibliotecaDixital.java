package com.bibliotecaDixital;

public class XestionBibliotecaDixital {
    public static void main(String[] args) {
        System.out.println("Biblioteca Digital");
        System.out.println("====================");
        
    }

    private List<RecursoDixital> recursos;
    
    public XestionBibliotecaDixital() {
        this.recursos = new ArrayList<>();
    }
    
    public void agregarRecurso(RecursoDixital recurso) {
        recursos.add(recurso);
        System.out.println("Recurso '" + recurso.getTitulo() + "' agregado a la biblioteca.");
    }

    public void mostrarTodosLosRecursos() {
        System.out.println("=== TODOS LOS RECURSOS ===");
        recursos.forEach(RecursoDixital::mostrarInformacion);
    }

    // PASO 5: Uso de expresiones lambda para filtrar
    
    // Filtrar recursos disponibles

    // Filtrar por tipo de recurso
    public List<RecursoDixital> filtrarPorTipo(Class<?> tipo) {
        return recursos.stream()
                .filter(tipo::isInstance)
                .collect(Collectors.toList());
    }

    // Filtrar libros por autor
    public List<Libro> filtrarLibrosPorAutor(String autor) {
        return recursos.stream()
                .filter(recurso -> recurso instanceof Libro)
                .map(recurso -> (Libro) recurso)
                .filter(libro -> libro.getAutor().toLowerCase().contains(autor.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Filtrar Revista por autor
    public List<Revista> filtrarRevistasPorAutor(String autor) {
        return recursos.stream()
                .filter(recurso -> recurso instanceof Revista)
                .map(recurso -> (Revista) recurso)
                .filter(revista -> revista.getAutor().toLowerCase().contains(autor.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Filtrar Revista por autor
    public List<Audiolibro> filtrarAudioLibroPorAutor(String autor) {
        return recursos.stream()
                .filter(recurso -> recurso instanceof Audiolibro)
                .map(recurso -> (Audiolibro) recurso)
                .filter(audioLibro -> audioLibro.getAutor().toLowerCase().contains(autor.toLowerCase()))
                .collect(Collectors.toList());
    }
}
