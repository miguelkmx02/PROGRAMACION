import java.time.LocalDate;
import java.time.Period;

public class Cliente {

    // DNI del cliente, debe estar bien formado (8 números y una letra)
    private String dni;
    private String nombre;
    // Código único de socio, por ejemplo S-0001
    private String numSocio;
    private String direccion;
    private LocalDate fechaNacimiento;
    private LocalDate fechaBaja;
    // Fila de las películas que tiene alquiladas ahora mismo
    private Pelicula[] peliculasAlquiladas;

    // Constructor: crea un cliente nuevo comprobando sus datos
    public Cliente(String dni, String nombre, String numSocio,
                   String direccion, LocalDate fechaNacimiento) {

        // Si el DNI no son 8 números y una letra, no se crea el cliente
        if (dni == null || !dni.matches("[0-9]{8}[A-Za-z]")) {
            throw new IllegalArgumentException("DNI no válido");
        }
        // Si tiene menos de 18 años, no se crea el cliente
        if (fechaNacimiento == null
                || Period.between(fechaNacimiento, LocalDate.now()).getYears() < 18) {
            throw new IllegalArgumentException("El cliente debe ser mayor de edad");
        }

        this.dni = dni;
        this.nombre = nombre;
        this.numSocio = numSocio;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        // Un cliente nuevo no está de baja y no tiene películas alquiladas
        this.fechaBaja = null;
        this.peliculasAlquiladas = new Pelicula[0];
    }

    // Getters
    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNumSocio() {
        return numSocio;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public Pelicula[] getPeliculasAlquiladas() {
        return peliculasAlquiladas;
    }

    // Setters: solo lo que puede cambiar después de crear el cliente
    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public void setPeliculasAlquiladas(Pelicula[] peliculasAlquiladas) {
        this.peliculasAlquiladas = peliculasAlquiladas;
    }

    // Devuelve un texto con la información general del cliente
    public String mostrarInfoCliente() {
        StringBuilder sb = new StringBuilder();
        sb.append("DNI: ").append(dni);
        sb.append("\nNombre: ").append(nombre);
        sb.append("\nNúmero de socio: ").append(numSocio);
        sb.append("\nDirección: ").append(direccion);
        sb.append("\nFecha de nacimiento: ").append(fechaNacimiento);
        return sb.toString();
    }

    // Devuelve un texto con las películas que tiene alquiladas
    public String mostrarPeliculasAlquiladas() {
        StringBuilder sb = new StringBuilder();
        sb.append("Películas alquiladas por ").append(nombre).append(":\n");

        if (peliculasAlquiladas.length == 0) {
            sb.append("No tiene películas alquiladas.");
        } else {
            for (Pelicula p : peliculasAlquiladas) {
                sb.append(p.mostrarInfoPelicula()).append("\n\n");
            }
        }
        return sb.toString();
    }
}

