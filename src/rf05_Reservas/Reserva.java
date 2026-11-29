/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rf05_Reservas;

import rf01_personal.Empleado;
import rf02_canchas.Cancha;
import rf03_jugadores.Jugador;

/**
 *
 * @author Giannis
 */
public class Reserva 
{
    public static int PENDIENTE = 1;
    public static int CONFIRMADA = 2;
    public static int EN_JUEGO = 3;
    public static int FINALIZADA = 4;
    public static int CANCELADA = 5;
    
    private int numero, duracion, horaInicio, estado;
    private String fecha;
    private Jugador titular;
    private Jugador[] participantes;
    private Cancha cancha;
    private Empleado registradoPor; // parte del Recepcionista
    private DetalleServicio[] detalles;

    public Reserva(Jugador titular, Cancha cancha, String fecha, int horaInicio, int duracion,
                   Jugador[] participantes, DetalleServicio[] detalles, Empleado registradoPor) {
        this.titular = titular;
        this.cancha = cancha;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.registradoPor = registradoPor;
        
        this.numero = 0; // se asignará en GestorReservas
        this.estado = PENDIENTE;
        
        if (participantes == null)
        {
            participantes = new Jugador[0];
        }
        else
        {
            this.participantes = new Jugador[participantes.length];
        }
        for (int i=0;i<participantes.length;i++)
        {
            this.participantes[i] = participantes[i];
        }
        
        if (detalles == null)
        {
            detalles = new DetalleServicio[0];
        }
        else
        {
            this.detalles = new DetalleServicio[detalles.length];
        }
        for (int i=0;i<detalles.length;i++)
        {
            this.detalles[i] = detalles[i];
        }
        
    }
    
    
    // ----------------- Getter y setters ---------------------------

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(int horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Jugador getTitular() {
        return titular;
    }

    public void setTitular(Jugador titular) {
        this.titular = titular;
    }

    public Jugador[] getParticipantes() {
        return participantes;
    }

    public void setParticipantes(Jugador[] participantes) {
        this.participantes = participantes;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public void setCancha(Cancha cancha) {
        this.cancha = cancha;
    }

    public Empleado getRegistradoPor() {
        return registradoPor;
    }

    public void setRegistradoPor(Empleado registradoPor) {
        this.registradoPor = registradoPor;
    }

    public DetalleServicio[] getDetalles() {
        return detalles;
    }

    public void setDetalles(DetalleServicio[] detalles) {
        this.detalles = detalles;
    }
    
    
    
    // ------------------- Métodos de la reserva ---------------------
    
    public int getHoraFin()
    {
        return horaInicio + duracion;
    }
    
    public boolean seCruzaCon(Reserva ref2)
    {
        if (this.cancha.getCodigo() != ref2.getCancha().getCodigo())
        {
            return false;
        }
        if (!this.fecha.equalsIgnoreCase(ref2.getFecha()))
        {
            return false;
        }
        return this.horaInicio < ref2.getHoraFin() && ref2.getHoraInicio() < this.getHoraFin(); // devolver si se cruza o no
    }
    
    public double calcularAlquiler() // double porque en rf02 la tarifa está como double
    {
        double total = 0;
        for (int i=horaInicio;i<getHoraFin();i++)
        {
            total = total + cancha.CalcularTarifa(i);
        }
        return total;
    }
    
    public String getEstadoTexto()
    {
        if (estado == PENDIENTE)
        {
            return "Pendiente";
        }
        if (estado == CONFIRMADA)
        {
            return "Confirmada";
        }
        if (estado == EN_JUEGO)
        {
            return "En Juego";
        }
        if (estado == FINALIZADA)
        {
            return "Finalizada";
        }
        return "Cancelada";
    }
    
    public String InfoReserva()
    {
        return "Reserva Nro. " + this.numero +
               "\nCancha: " + this.cancha.getNombre() +
               "\nFecha: " + this.fecha +
               "\nHorario: " + this.horaInicio + ":00 hasta " + getHoraFin() + ":00" +
               "\nEstado: " + getEstadoTexto();
    }
    
    @Override
    public String toString()
    {
        return "Reserva Nro. " + numero + " - " + cancha.getNombre() + " - " + fecha + " de " + horaInicio + ":00 a "
                + getHoraFin() + ":00 (" + getEstadoTexto() + ")";
    }
    
}
