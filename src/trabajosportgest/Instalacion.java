package trabajosportgest;

public class Instalacion {

    public static final double IVA = 0.21;
    public static int numeroInstalaciones = 0;

    public String nombre;
    public String tipo;
    public double precioHora;
    public boolean disponible;

    public Instalacion() {
        numeroInstalaciones++;
    }
    
    

    
     
   

    public void mostrarInformacion() {
        System.out.println("Nombre" + nombre);
        System.out.println("Tipo" + tipo);
        System.out.println("Precio por hora" + precioHora);
        System.out.println("Disponibilidad" + disponible);
    }

    public double calcularPrecio(int horas) {
        double precio = precioHora * horas;
        return precio = precio * IVA;

    }
    
    public void cambiarDisponibilidad(boolean dsiponible){
        this.disponible = disponible;
        
        
    }
    
    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }
    


