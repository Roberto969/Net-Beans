package trabajosportgest;

public class Main {

    public static void main(String[] args) {

        // Instalación nº1
        Instalacion padel = new Instalacion("Pista A", "Pádel", 11);
        System.out.println("Nombre: " + padel.getNombre());
        System.out.println("Tipo: " + padel.getTipo());
        System.out.println("Precio por hora: " + padel.getPrecioHora() + "€");
        System.out.println("Disponibilidad: " + (padel.isDisponible() ? "Sí" : "No"));
        System.out.println("Instalaciones creadas: " + Instalacion.getNumeroInstalaciones());

        // Instalación nº2
        Instalacion tenis = new Instalacion("Pista Rafael Nadal", "Tierra batida", 15);
        System.out.println("Nombre: " + tenis.getNombre());
        System.out.println("Tipo: " + tenis.getTipo());
        System.out.println("Precio por hora: " + tenis.getPrecioHora() + "€");
        System.out.println("Disponibilidad: " + (tenis.isDisponible() ? "Sí" : "No"));

        // Instalación nº3
        Instalacion futbol = new Instalacion("Estadio El Cigüela", "Artificial", 15);
        System.out.println("Nombre: " + futbol.getNombre());
        System.out.println("Tipo de césped: " + futbol.getTipo());
        System.out.println("Precio por hora: " + futbol.getPrecioHora() + "€");
        System.out.println("Disponibilidad: " + (futbol.isDisponible() ? "Sí" : "No"));

        System.out.println("Instalaciones creadas: " + Instalacion.getNumeroInstalaciones());
    }
}