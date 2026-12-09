package trabajosportgest;

import java.time.LocalDate;
import java.time.LocalTime;

public class reserva {

    //Creación atributos
    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;


//Constructor

    public reserva(String codigo, String nombreCliente, Instalacion instalacion,
            LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;

    }
    






}





