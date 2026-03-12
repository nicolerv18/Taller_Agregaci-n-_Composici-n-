/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.editorial;
   import java.time.LocalDate;
/**
 *
 * @author Niki
 */
public class Editorial {

public class Main {

    public static void main(String[] args) {

        // Crear autores
        Autor autor1 = new Autor("Gabriel García Márquez", 87);
        Autor autor2 = new Autor("Mario Vargas Llosa", 88);

        // Crear libro
        Libro libro1 = new Libro(
                "Cien Años de Soledad",
                "123-456-789",
                LocalDate.of(1967, 5, 30)
        );

        // Agregar autores al libro (agregación)
        libro1.agregarAutor(autor1);
        libro1.agregarAutor(autor2);

        // Agregar capítulos al libro (composición)
        libro1.agregarCapitulo("Capítulo 1", 25);
        libro1.agregarCapitulo("Capítulo 2", 30);
        libro1.agregarCapitulo("Capítulo 3", 28);

        // Mostrar información
        System.out.println("Libro creado: " + libro1.getTitulo());
        System.out.println("Autor 1: " + autor1.getNombre());
        System.out.println("Autor 2: " + autor2.getNombre());

        // Eliminar un autor
        libro1.eliminarAutor(autor2);

        System.out.println("Autor 2 eliminado del libro.");
    }
}

}
