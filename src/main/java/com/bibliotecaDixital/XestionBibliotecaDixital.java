package com.bibliotecaDixital;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;

public class XestionBibliotecaDixital {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        XestionBibliotecaDixital biblioteca = new XestionBibliotecaDixital();
        int opcion;

        do {
            System.out.println("\nBiblioteca Dixital - Menú");
            System.out.println("====================");
            System.out.println("1. Engadir Libro");
            System.out.println("2. Engadir Revista");
            System.out.println("3. Engadir Audiolibro");
            System.out.println("4. Mostrar todos os recursos");
            System.out.println("5. Filtrar por tipo de recurso");
            System.out.println("6. Filtrar Libros por autor");
            System.out.println("0. Saír");
            System.out.print("Introduza a súa opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                case 1:
                    System.out.print("Título do libro: ");
                    String tituloLibro = scanner.nextLine();
                    System.out.print("ISBN do libro: ");
                    String isbnLibro = scanner.nextLine();
                    System.out.print("Autor do libro: ");
                    String autorLibro = scanner.nextLine();
                    System.out.print("Editorial do libro: ");
                    String editorialLibro = scanner.nextLine();
                    biblioteca.agregarRecurso(new Libro(tituloLibro, isbnLibro, autorLibro, editorialLibro));
                    break;
                case 2:
                    System.out.print("Título da revista: ");
                    String tituloRevista = scanner.nextLine();
                    System.out.print("ISSN da revista: ");
                    String issnRevista = scanner.nextLine();
                    System.out.print("Número de edición: ");
                    int numEdicion = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Introduza a data da revista (yyyy-MM-dd): ");
                    String fechaInput = scanner.nextLine();
                    LocalDate fecha = LocalDate.parse(fechaInput);
                    biblioteca.agregarRecurso(new Revista(tituloRevista, issnRevista, numEdicion, fecha));
                    break;
                case 3:
                    System.out.print("Título do audiolibro: ");
                    String tituloAudio = scanner.nextLine();
                    System.out.print("Duración do audiolibro en minutos: ");
                    int duracionAudio = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Narrador do audiolibro: ");
                    String narradorAudio = scanner.nextLine();
                    biblioteca.agregarRecurso(new Audiolibro(tituloAudio, duracionAudio, narradorAudio));
                    break;
                case 4:
                    biblioteca.mostrarTodosLosRecursos();
                    break;
                case 5:
                    System.out.println("Filtrar por tipo:");
                    System.out.println("1. Libro");
                    System.out.println("2. Revista");
                    System.out.println("3. Audiolibro");
                    System.out.print("Introduza o número do tipo a filtrar: ");
                    int tipoOpcion = scanner.nextInt();
                    scanner.nextLine();
                    List<RecursoDixital> recursosFiltrados = new ArrayList<>();
                    switch (tipoOpcion) {
                        case 1:
                            recursosFiltrados = biblioteca.filtrarPorTipo(Libro.class);
                            break;
                        case 2:
                            recursosFiltrados = biblioteca.filtrarPorTipo(Revista.class);
                            break;
                        case 3:
                            recursosFiltrados = biblioteca.filtrarPorTipo(Audiolibro.class);
                            break;
                        default:
                            System.out.println("Opción de tipo inválida.");
                            break;
                    }
                    if (!recursosFiltrados.isEmpty()) {
                        System.out.println("=== RECURSOS FILTRADOS ===");
                        recursosFiltrados.forEach(RecursoDixital::mostrarInformacion);
                    } else {
                        System.out.println("Non se atoparon recursos do tipo seleccionado.");
                    }
                    break;
                case 6:
                    System.out.print("Introduza o autor a buscar: ");
                    String autorBuscarLibro = scanner.nextLine();
                    List<Libro> librosPorAutor = biblioteca.filtrarLibrosPorAutor(autorBuscarLibro);
                    if (!librosPorAutor.isEmpty()) {
                        System.out.println("=== LIBROS POR AUTOR ===");
                        librosPorAutor.forEach(RecursoDixital::mostrarInformacion);
                    } else {
                        System.out.println("Non se atoparon libros para o autor especificado.");
                    }
                    break;
                case 0:
                    System.out.println("Saíndo da Biblioteca Dixital. ¡Ata pronto!");
                    break;
                default:
                    System.out.println("Opción non válida. Inténteo de novo.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private List<RecursoDixital> recursos;
    
    public XestionBibliotecaDixital() {
        this.recursos = new ArrayList<>();
    }
    
    public void agregarRecurso(RecursoDixital recurso) {
        recursos.add(recurso);
        System.out.println("Recurso \'" + recurso.getTitulo() + "\' engadido á biblioteca.");
    }

    public void mostrarTodosLosRecursos() {
        if (recursos.isEmpty()) {
            System.out.println("A biblioteca está baleira.");
            return;
        }
        System.out.println("=== TODOS OS RECURSOS ===");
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

}
