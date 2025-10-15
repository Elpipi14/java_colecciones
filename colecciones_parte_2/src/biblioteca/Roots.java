/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package biblioteca;
import java.util.List;


/**
 *
 * @author andres.piuzzi
 */
public class Roots {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          // 1) Creamos una biblioteca
        Biblioteca b = new Biblioteca("Central");

        // 2) Crear al menos tres autores
        Autor a1 = new Autor("A01", "Jorge Luis Borges", "Argentina");
        Autor a2 = new Autor("A02", "Gabriel Garcia Marquez", "Colombia");
        Autor a3 = new Autor("A03", "Isabel Allende", "Chile");

        // 3) Agregar 5 libros asociados a alguno de los autores
        b.agregarLibro("ISBN-1", "El Aleph", 1949, a1);
        b.agregarLibro("ISBN-2", "Ficciones", 1944, a1);
        b.agregarLibro("ISBN-3", "Cien anos de soledad", 1967, a2);
        b.agregarLibro("ISBN-4", "La casa de los espiritus", 1982, a3);
        b.agregarLibro("ISBN-5", "El coronel no tiene quien le escriba", 1961, a2);

        // 4) Listar todos los libros con su informacion y autor
        System.out.println("== Listado de libros ==");
        b.listarLibros();
//
//        // 5) Buscar un libro por su ISBN y mostrar su informacion
//        System.out.println("\n== Buscar ISBN-3 ==");
//        Libro buscado = b.buscarLibroPorIsbn("ISBN-3");
//        if (buscado != null) buscado.mostrarInfo();
//
//        // 6) Filtrar y mostrar libros publicados en un anio especifico
//        System.out.println("\n== Libros de 1944 ==");
//        List<Libro> de1944 = b.filtrarLibrosPorAnio(1944);
//        for (Libro l : de1944) l.mostrarInfo();
//
//        // 7) Eliminar un libro por su ISBN y listar los restantes
//        System.out.println("\n== Eliminar ISBN-2 y listar restantes ==");
//        b.eliminarLibro("ISBN-2");
//        b.listarLibros();
//
//        // 8) Mostrar la cantidad total de libros
//        System.out.println("\nCantidad total de libros: " + b.obtenerCantidadLibros());
//
//        // 9) Listar todos los autores disponibles
//        System.out.println("\n== Autores disponibles ==");
//        b.mostrarAutoresDisponibles();
    }
    
}
