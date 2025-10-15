/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author andres.piuzzi
 */
// Biblioteca.java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Biblioteca {
    private String nombre;
    private final ArrayList<Libro> libros = new ArrayList<>();

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    // agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor)
    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        libros.add(new Libro(isbn, titulo, anioPublicacion, autor));
    }

    // listarLibros()
    public void listarLibros() {
        if (libros.isEmpty()) {
            System.out.println("(sin libros)");
            return;
        }
        for (Libro l : libros) l.mostrarInfo();
    }

    // buscarLibroPorIsbn(String isbn)
    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro l : libros) if (l.getIsbn().equals(isbn)) return l;
        return null;
    }

    // eliminarLibro(String isbn)
    public boolean eliminarLibro(String isbn) {
        return libros.removeIf(l -> l.getIsbn().equals(isbn));
    }

    // obtenerCantidadLibros()
    public int obtenerCantidadLibros() {
        return libros.size();
    }

    // filtrarLibrosPorAnio(int anio)
    public List<Libro> filtrarLibrosPorAnio(int anio) {
        ArrayList<Libro> out = new ArrayList<>();
        for (Libro l : libros) if (l.getAnioPublicacion() == anio) out.add(l);
        return out;
    }

    // mostrarAutoresDisponibles()
    public void mostrarAutoresDisponibles() {
        Set<String> autores = new HashSet<>();
        for (Libro l : libros) autores.add(l.getAutor().getNombre());
        if (autores.isEmpty()) {
            System.out.println("(sin autores)");
            return;
        }
        System.out.println("Autores disponibles:");
        for (String a : autores) System.out.println("- " + a);
    }
}

