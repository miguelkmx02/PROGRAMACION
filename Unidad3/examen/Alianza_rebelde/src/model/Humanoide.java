package model;
import java.time.LocalDate;

public abstract class Humanoide {
    protected String nombre;
    protected LocalDate Fechanacimiento;
    protected String PlanetaOrigen;
    protected String Nidentificacion;
    protected String DEI;


public Humanoide (String nombre,LocalDate Fechanacimiento,String PlanetaOrigen,String Nidentificacion, String DEI ){
        this.nombre = nombre;
        this.PlanetaOrigen = PlanetaOrigen;
        this.Nidentificacion = Nidentificacion;
        this.DEI = DEI;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getPlanetaOrigen() {
        return this.PlanetaOrigen;
    }
    public LocalDate Fechanacimiento{
        this.Fechanacimiento = Fechanacimiento;
    }

    public String getNidentificacion() {
        return this.Nidentificacion;
    }

    public String getDEI() {
        return this.DEI;
    }
    public abstract String Calcularedad();
}
@Override
public String toString(){
    StringBuilder sb = new StringBuilder();
    sb.append("Nombre: ").append(this.nombre).append("\n");
    sb.append("Planeta Origen: ").append(this.PlanetaOrigen).append("\n");
    sb.append("Fecha de Nacimiento: ").append(this.Fechanacimiento).append("\n");
    sb.append("Numero de identificacion: ").append(this.Nidentificacion).append("\n");
    sb.append("DEI: ").append(this.DEI).append("\n");
    sb.append("Edad: ").append(this.Calcularedad).append("\n");

    return sb.toString();
}