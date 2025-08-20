// src/main/java/com/literalura/LiteraluraApplication.java
package com.literalura;

import com.literalura.service.APIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {
    @Autowired
    private APIService apiService;

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    buscarLibro(scanner);
                    break;
                case 2:
                    listarLibros();
                    break;
                case 3:
                    listarAutores();
                    break;
                case 4:
                    autoresVivosEnAnio(scanner);
                    break;
                case 5:
                    librosPorIdioma(scanner);
                    break;
            }
        } while (opcion != 0);
        scanner.close();
    }

    private void buscarLibro(Scanner scanner) throws Exception {
        System.out.print("Título del libro: ");
        String titulo = scanner.nextLine();
        Libro libro = apiService.buscarLibroPorTitulo(titulo);
        // Guardar en DB y mostrar datos
    }

    private void librosPorIdioma(Scanner scanner) {
        System.out.print("Idioma (en/es/fr/pt): ");
        String idioma = scanner.nextLine();
        // Usar LibroRepository para buscar
    }

    // Implementar otros métodos similares
}