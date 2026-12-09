package trabajosportgest;

public class Instalacion {

    public static final double IVA = 0.21;
    public static int numeroInstalaciones = 0;

    private String nombre;
    private String tipo;
    private double precioHora;
    private boolean disponible;

    public Instalacion(String nombre, String tipo, double precioHora) {
        this.nombre = nombre;
        this.tipo = tipo;
        setPrecioHora(precioHora);
        this.disponible = true;
        numeroInstalaciones++;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }/**
 *
 * @author usumaniana
 */

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPrecioHora(double precioHora) {
        if (precioHora < 0) {
            System.out.println("El precio no puede ser negativo");
        } else {
            this.precioHora = precioHora;
        }
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Precio por hora: " + precioHora + "€");
        System.out.println("Disponibilidad: " + (disponible ? "Sí" : "No"));
    }

    public double calcularPrecio(int horas) {
        double precio = precioHora * horas;
        return precio * (1 + IVA);
    }

    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }

    //4.Constructor con nombre,tipo y el precio hora.
    public Instalacion(String nombre, String tipo, double precioHora) {
        this.nombre = nombre;
        this.tipo = tipo;
        setPrecioHora(precioHora);
        this.disponible = true;
        numeroInstalaciones++;
    }

    //Constructor que reciba los atributos
    public Instalacion(String nombre, String tipo, double precioHora, boolean disponible) {
        this.nombre = nombre;
        this.tipo = tipo;
        setPrecioHora(precioHora);
        this.disponible = disponible;
        numeroInstalaciones++;

    }

    //Constructor copia
    public Instalacion(Instalacion dos) {
        this.nombre = dos.nombre;
        this.tipo = dos.tipo;
        this.precioHora = dos.precioHora;
        this.disponible = dos.disponible;
    }

}



