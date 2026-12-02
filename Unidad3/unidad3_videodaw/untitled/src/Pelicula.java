import java.time.LocalDate;
import java.time.LocalDateTime;

public class Pelicula {
    private String cod;
    private String titulo;
    private Genero genero;
    private LocalDate fechaRegistro;
    private LocalDate fechaBaja;
    private LocalDateTime fechaAlquiler;
    private boolean isAlquilada;

    // Constructor: crea una película nueva con su código, título y género
    public Pelicula(String cod, String titulo, Genero genero) {
        this.cod = cod;
        this.titulo = titulo;
        this.genero = genero;
        // La fecha de registro es la de hoy: el día que llega a la tienda
        this.fechaRegistro = LocalDate.now();
        // Una película recién llegada no tiene baja, ni alquiler, ni está alquilada
        this.fechaBaja = null;
        this.fechaAlquiler = null;
        this.isAlquilada = false;
    }
    // Getters: la ventanilla para leer las cajas desde fuera
    public String getCod() {
        return cod;
    }

    public String getTitulo() {
        return titulo;
    }

    public Genero getGenero() {
        return genero;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public LocalDateTime getFechaAlquiler() {
        return fechaAlquiler;
    }

    public boolean isAlquilada() {
        return isAlquilada;
    }

    // Setters: la ventanilla para cambiar solo las cajas que pueden cambiar
    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public void setFechaAlquiler(LocalDateTime fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public void setAlquilada(boolean alquilada) {
        this.isAlquilada = alquilada;
    }

    // Devuelve un texto con toda la información de la película
    public String mostrarInfoPelicula() {
        // Crea el borrador del texto, que empieza vacío
        StringBuilder sb = new StringBuilder();

        // append significa "añade esto al final del borrador"
        sb.append("Código: ").append(cod);
        sb.append("\nTítulo: ").append(titulo);
        sb.append("\nGénero: ").append(genero);
        sb.append("\nFecha de registro: ").append(fechaRegistro);
        sb.append("\n¿Está alquilada?: ").append(isAlquilada);

        // Convierte el borrador en el texto final y lo devuelve
        return sb.toString();
    }
}