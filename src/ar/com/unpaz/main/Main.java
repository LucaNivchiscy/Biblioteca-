package ar.com.unpaz.main;

import java.util.Scanner;

import ar.com.unpaz.model.Libro;
import ar.com.unpaz.repository.LecturaArchivos;
import ar.com.unpaz.service.GestionLibroService;
import ar.com.unpaz.serviceimpl.GestionLibroImpl;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestionLibroService service = new GestionLibroImpl(new LecturaArchivos());
        int opcion;
        do {
            printMenu();
            while (!scanner.hasNextInt()) {
                System.out.println("Opcion invalida, ingrese un numero.");
                scanner.nextLine();
            }
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
            case 1:
                service.listarLibros();
                break;
            case 2:
                System.out.print("Ingrese el codigo del libro: ");
                String codigo = scanner.nextLine();
                Libro libro = service.obtenerLibro(codigo);
                if (libro != null) {
                    System.out.println(libro);
                }
                break;
            case 3:
                System.out.print("Ingrese el codigo del libro para prestar: ");
                String codigoPrestar = scanner.nextLine();
                service.cambiarEstado(codigoPrestar, false);
                break;
            case 4:
                System.out.print("Ingrese el codigo del libro para devolver: ");
                String codigoDevolver = scanner.nextLine();
                service.cambiarEstado(codigoDevolver, true);
                break;
            case 5:
                service.mostrarPrestados();
                break;
            case 6:
                service.cantidadLibrosPrestados();
                break;
            case 7:
                service.libroAntiguo();
                break;
            case 0:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opcion invalida.");
                break;
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n==== Menu Biblioteca ====");
        System.out.println("1. Listar libros");
        System.out.println("2. Buscar libro por codigo");
        System.out.println("3. Prestar libro");
        System.out.println("4. Devolver libro");
        System.out.println("5. Mostrar libros prestados");
        System.out.println("6. Cantidad de libros prestados");
        System.out.println("7. Libro mas antiguo");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }
}
