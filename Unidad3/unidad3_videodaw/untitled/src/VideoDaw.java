import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class VideoDaw {

    private String cif;
    private String direccion;
    private LocalDate fechaAlta;
    // Las dos listas empiezan vacías y crecen cuando se registra algo
    private Pelicula[] peliculasRegistradas;
    private Cliente[] clientesRegistrados;

    // Constructor: el CIF debe estar bien formado (1 letra, 7 números y 1 letra o número)
    public VideoDaw(String cif, String direccion) {
        if (cif == null || !cif.matches("[A-Za-z][0-9]{7}[A-Za-z0-9]")) {
            throw new IllegalArgumentException("CIF no válido");
        }
        this.cif = cif;
        this.direccion = direccion;
        // La fecha de alta es la de hoy
        this.fechaAlta = LocalDate.now();
        this.peliculasRegistradas = new Pelicula[0];
        this.clientesRegistrados = new Cliente[0];
    }

    // Busca una película por su código. Devuelve null si no existe
    public Pelicula buscarPelicula(String cod) {
        for (Pelicula p : peliculasRegistradas) {
            if (p.getCod().equalsIgnoreCase(cod)) {
                return p;
            }
        }
        return null;
    }

    // Busca un cliente por su DNI. Devuelve null si no existe
    public Cliente buscarCliente(String dni) {
        for (Cliente c : clientesRegistrados) {
            if (c.getDni().equalsIgnoreCase(dni)) {
                return c;
            }
        }
        return null;
    }

    // Registra una película si no está ya registrada
    public boolean registrarPelicula(Pelicula p) {
        if (p == null || buscarPelicula(p.getCod()) != null) {
            return false;
        }
        // Agranda la lista en un hueco y guarda la película en el último
        peliculasRegistradas = Arrays.copyOf(peliculasRegistradas, peliculasRegistradas.length + 1);
        peliculasRegistradas[peliculasRegistradas.length - 1] = p;
        return true;
    }

    // Registra un cliente si no está ya registrado
    public boolean registrarCliente(Cliente c) {
        if (c == null || buscarCliente(c.getDni()) != null) {
            return false;
        }
        clientesRegistrados = Arrays.copyOf(clientesRegistrados, clientesRegistrados.length + 1);
        clientesRegistrados[clientesRegistrados.length - 1] = c;
        return true;
    }

    // Alquila una película a un cliente si se puede
    public boolean alquilarPelicula(Pelicula p, Cliente c) {
        // Los dos deben existir y estar registrados
        if (p == null || c == null
                || buscarPelicula(p.getCod()) == null
                || buscarCliente(c.getDni()) == null) {
            return false;
        }
        // La película no puede estar ya alquilada ni de baja, ni el cliente de baja
        if (p.isAlquilada() || p.getFechaBaja() != null || c.getFechaBaja() != null) {
            return false;
        }
        // Añade la película a la lista del cliente
        Pelicula[] nuevas = Arrays.copyOf(c.getPeliculasAlquiladas(), c.getPeliculasAlquiladas().length + 1);
        nuevas[nuevas.length - 1] = p;
        c.setPeliculasAlquiladas(nuevas);
        // Marca la película como alquilada, con el momento exacto
        p.setAlquilada(true);
        p.setFechaAlquiler(LocalDateTime.now());
        return true;
    }

    // Devuelve una película y avisa si han pasado más de 48 horas
    public boolean devolverPelicula(Pelicula p, Cliente c) {
        if (p == null || c == null || !p.isAlquilada()) {
            return false;
        }
        // Comprueba que ese cliente es quien la tiene alquilada
        boolean latiene = false;
        for (Pelicula alquilada : c.getPeliculasAlquiladas()) {
            if (alquilada.getCod().equalsIgnoreCase(p.getCod())) {
                latiene = true;
            }
        }
        if (!latiene) {
            return false;
        }
        // Horas transcurridas desde el alquiler
        long horas = Duration.between(p.getFechaAlquiler(), LocalDateTime.now()).toHours();
        if (horas > 48) {
            System.out.println("ADVERTENCIA: se ha superado el plazo máximo de 48 horas.");
        }
        // Quita la película de la lista del cliente
        Pelicula[] antiguas = c.getPeliculasAlquiladas();
        Pelicula[] nuevas = new Pelicula[antiguas.length - 1];
        int j = 0;
        for (Pelicula alquilada : antiguas) {
            if (!alquilada.getCod().equalsIgnoreCase(p.getCod())) {
                nuevas[j] = alquilada;
                j++;
            }
        }
        c.setPeliculasAlquiladas(nuevas);
        // La película vuelve a estar libre
        p.setAlquilada(false);
        p.setFechaAlquiler(null);
        return true;
    }

    // Da de baja a un cliente si no tiene películas alquiladas
    public boolean darBajaCliente(Cliente c) {
        if (c == null || buscarCliente(c.getDni()) == null
                || c.getFechaBaja() != null
                || c.getPeliculasAlquiladas().length > 0) {
            return false;
        }
        c.setFechaBaja(LocalDate.now());
        return true;
    }

    // Da de baja una película si no está alquilada
    public boolean darBajaPelicula(Pelicula p) {
        if (p == null || buscarPelicula(p.getCod()) == null
                || p.getFechaBaja() != null || p.isAlquilada()) {
            return false;
        }
        p.setFechaBaja(LocalDate.now());
        return true;
    }

    // Devuelve un texto con la información general del videoclub
    public String mostrarInfoVideoClub() {
        StringBuilder sb = new StringBuilder();
        sb.append("CIF: ").append(cif);
        sb.append("\nDirección: ").append(direccion);
        sb.append("\nFecha de alta: ").append(fechaAlta);
        sb.append("\nPelículas registradas: ").append(peliculasRegistradas.length);
        sb.append("\nClientes registrados: ").append(clientesRegistrados.length);
        return sb.toString();
    }

    // Devuelve un texto con todas las películas registradas
    public String mostrarPeliculasRegistradas() {
        StringBuilder sb = new StringBuilder();
        if (peliculasRegistradas.length == 0) {
            sb.append("No hay películas registradas.");
        } else {
            for (Pelicula p : peliculasRegistradas) {
                sb.append(p.mostrarInfoPelicula()).append("\n\n");
            }
        }
        return sb.toString();
    }

    // Devuelve un texto con todos los clientes registrados
    public String mostrarClientesRegistrados() {
        StringBuilder sb = new StringBuilder();
        if (clientesRegistrados.length == 0) {
            sb.append("No hay clientes registrados.");
        } else {
            for (Cliente c : clientesRegistrados) {
                sb.append(c.mostrarInfoCliente()).append("\n\n");
            }
        }
        return sb.toString();
    }
}