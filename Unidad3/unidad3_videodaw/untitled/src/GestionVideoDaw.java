import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class GestionVideoDaw {

    // El "oído" del programa: lee lo que escribe el usuario
    private static Scanner sc = new Scanner(System.in);
    // El videoclub. null significa "todavía no se ha creado"
    private static VideoDaw videoDaw = null;

    public static void main(String[] args) {
        int opcion = 0;

        // Repite el menú hasta que el usuario elija 8
        do {
            System.out.println();
            System.out.println("===== VIDEODAW =====");
            System.out.println("1. Crear y registrar VideoClub");
            System.out.println("2. Registrar película");
            System.out.println("3. Crear y registrar cliente");
            System.out.println("4. Alquilar película");
            System.out.println("5. Devolver película");
            System.out.println("6. Dar de baja cliente");
            System.out.println("7. Dar de baja película");
            System.out.println("8. Salir");
            System.out.print("Elige una opción: ");

            try {
                // Convierte lo escrito (texto) en un número
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                        crearVideoDaw();
                        break;
                    case 2:
                        registrarPelicula();
                        break;
                    case 3:
                        registrarCliente();
                        break;
                    case 4:
                        alquilarPelicula();
                        break;
                    case 5:
                        devolverPelicula();
                        break;
                    case 6:
                        darBajaCliente();
                        break;
                    case 7:
                        darBajaPelicula();
                        break;
                    case 8:
                        System.out.println("Fin del programa.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
            } catch (NumberFormatException e) {
                // Si escribe letras en vez de un número
                System.out.println("ERROR: debes escribir un número.");
            }
        } while (opcion != 8);
    }

    // Escribe una pregunta y devuelve lo que responde el usuario
    private static String pedir(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    private static void crearVideoDaw() {
        if (videoDaw != null) {
            System.out.println("El videoclub ya está creado.");
            return;
        }
        String cif = pedir("CIF: ");
        String direccion = pedir("Dirección: ");
        try {
            videoDaw = new VideoDaw(cif, direccion);
            System.out.println("Videoclub creado correctamente.");
        } catch (IllegalArgumentException e) {
            // El constructor lanza el error si el CIF no es válido
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void registrarPelicula() {
        if (videoDaw == null) {
            System.out.println("Primero debes crear el videoclub.");
            return;
        }
        String cod = pedir("Código (ej. P-0001): ");
        String titulo = pedir("Título: ");

        // Enseña los géneros posibles, que salen del enum
        System.out.println("Géneros disponibles:");
        for (Genero g : Genero.values()) {
            System.out.println(g);
        }
        try {
            // Convierte el texto escrito en un valor del enum
            Genero genero = Genero.valueOf(pedir("Género: ").toUpperCase());
            Pelicula p = new Pelicula(cod, titulo, genero);
            if (videoDaw.registrarPelicula(p)) {
                System.out.println("Película registrada correctamente.");
            } else {
                System.out.println("Esa película ya está registrada.");
            }
        } catch (IllegalArgumentException e) {
            // Salta si el género escrito no está en el enum
            System.out.println("ERROR: género no válido.");
        }
    }

    private static void registrarCliente() {
        if (videoDaw == null) {
            System.out.println("Primero debes crear el videoclub.");
            return;
        }
        String dni = pedir("DNI: ");
        String nombre = pedir("Nombre: ");
        String numSocio = pedir("Número de socio (ej. S-0001): ");
        String direccion = pedir("Dirección: ");
        try {
            LocalDate fechaNacimiento = LocalDate.parse(pedir("Fecha de nacimiento (AAAA-MM-DD): "));
            Cliente c = new Cliente(dni, nombre, numSocio, direccion, fechaNacimiento);
            if (videoDaw.registrarCliente(c)) {
                System.out.println("Cliente registrado correctamente.");
            } else {
                System.out.println("Ese cliente ya está registrado.");
            }
        } catch (DateTimeParseException e) {
            System.out.println("ERROR: la fecha debe tener el formato AAAA-MM-DD.");
        } catch (IllegalArgumentException e) {
            // El constructor de Cliente lanza el error si el DNI o la edad no valen
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void alquilarPelicula() {
        if (videoDaw == null) {
            System.out.println("Primero debes crear el videoclub.");
            return;
        }
        Pelicula p = videoDaw.buscarPelicula(pedir("Código de la película: "));
        Cliente c = videoDaw.buscarCliente(pedir("DNI del cliente: "));
        if (videoDaw.alquilarPelicula(p, c)) {
            System.out.println("Alquiler realizado correctamente.");
        } else {
            System.out.println("No se ha podido alquilar la película.");
        }
    }

    private static void devolverPelicula() {
        if (videoDaw == null) {
            System.out.println("Primero debes crear el videoclub.");
            return;
        }
        Pelicula p = videoDaw.buscarPelicula(pedir("Código de la película: "));
        Cliente c = videoDaw.buscarCliente(pedir("DNI del cliente: "));
        if (videoDaw.devolverPelicula(p, c)) {
            System.out.println("Devolución realizada correctamente.");
        } else {
            System.out.println("No se ha podido devolver la película.");
        }
    }

    private static void darBajaCliente() {
        if (videoDaw == null) {
            System.out.println("Primero debes crear el videoclub.");
            return;
        }
        Cliente c = videoDaw.buscarCliente(pedir("DNI del cliente: "));
        if (videoDaw.darBajaCliente(c)) {
            System.out.println("Cliente dado de baja correctamente.");
        } else {
            System.out.println("No se ha podido dar de baja al cliente.");
        }
    }

    private static void darBajaPelicula() {
        if (videoDaw == null) {
            System.out.println("Primero debes crear el videoclub.");
            return;
        }
        Pelicula p = videoDaw.buscarPelicula(pedir("Código de la película: "));
        if (videoDaw.darBajaPelicula(p)) {
            System.out.println("Película dada de baja correctamente.");
        } else {
            System.out.println("No se ha podido dar de baja la película.");
        }
    }
}