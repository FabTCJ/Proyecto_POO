/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rf05_Reservas;

import javax.swing.JOptionPane;

/**
 *
 * @author Giannis
 */
public class GestorReservas 
{
    private Reserva[] reservas;
    private int conta;
    private int siguienteNum;

    public GestorReservas(int capacidad) 
    {
        this.reservas = new Reserva[capacidad];
        this.conta = 0;
        this.siguienteNum = 1;
    }
    
    // ----------------- Getters y setters ------------------------

    public Reserva[] getReservas() { // devuelve la lista de reservas sin campos vacios o null 
        Reserva[] copia = new Reserva[conta];
        for (int i = 0; i < conta; i++)
        {
            copia[i] = reservas[i];
        }
        return copia;
    }

    public void setReservas(Reserva[] reservas) {
        this.reservas = reservas;
    }

    public int getConta() {
        return conta;
    }

    public void setConta(int conta) {
        this.conta = conta;
    }

    public int getSiguienteNum() {
        return siguienteNum;
    }

    public void setSiguienteNum(int siguienteNum) {
        this.siguienteNum = siguienteNum;
    }
    
    
    // ----------------- Métodos del gestor de reservas --------------------
    
    public String CrearReserva(Reserva ref)
    {
        String error = Validar(ref);
        if (error != null)
        {
            return error; // mensaje del error que se puede usar en una ventana
        }
        
        // Asignar el numero de la reserva, luego incremetar el siguienteNum para la siguiente reserva
        ref.setNumero(siguienteNum);
        siguienteNum++;
        ref.setEstado(Reserva.PENDIENTE);

        // Se descuenta el stock ahora para que otra reserva no use las mismas unidades
        DetalleServicio[] detalles = ref.getDetalles();
        for (int i=0;i<detalles.length;i++)
        {
            detalles[i].getItem().descontarStock(detalles[i].getCantidad());
        }

        reservas[conta] = ref;
        conta++;
        return null;
    }
    
    // Método Validar() solo lo usa el CrearReserva
    // Para facilitar los mensajes de error se usa solo una función
    private String Validar(Reserva ref)
    {
        if (ref == null)
        {
            return "La reserva no puede estar vacía.";
        }
        if (conta == reservas.length)
        {
            return "Sin espacio disponible para la reserva";
        }
        if (ref.getTitular() == null)
        {
            return "Debe ingresar un jugador.";
        }
        if (ref.getCancha() == null)
        {
            return "Debe ingresar una cancha.";
        }
        if (ref.getFecha() == null)
        {
            return "La fecha es obligatoria.";
        }
        if (ref.getDuracion() < 1 || ref.getDuracion() > 3)
        {
            return "La duración debe ser de 1 a 3 horas.";
        }
        
        if (ref.getHoraInicio() < 8 || ref.getHoraFin() > 23) // verificar horarios válidos
        {
            return "La reserva de " + ajustarHora(ref.getHoraInicio()) + " a " + ajustarHora(ref.getHoraFin())
                    + " está fuera del horario de atención (08:00 a 23:00).";
        }
        
        if (!ref.getCancha().PuedeReservarse()) // verificar si la cancha está en mantenimiento
        {
            return "No se puede reservar la cancha " + ref.getCancha().getNombre() + " porque está en Mantenimiento.";
        }
        
        int cantParticipantes = ref.getParticipantes().length;
        if (cantParticipantes == 0) // verificar si la lista esta vacía
        {
            return "Debe haber al menos un participante.";
        }
        if (cantParticipantes > ref.getCancha().getCapacidadMaxima()) // verificar si excede la capacidad
        {
            return "La cantidad de participantes (" + cantParticipantes + ") supera la capacidad de la cancha "
                    + ref.getCancha().getNombre() + " (" + ref.getCancha().getCapacidadMaxima() + ").";
        }
        
        for (int i=0;i<conta;i++) // verificar si hay cruce con otra reserva
        {
            Reserva rsva2 = reservas[i];
            if (rsva2.getEstado() != Reserva.CANCELADA && ref.seCruzaCon(rsva2))
            {
                return "La cancha " + ref.getCancha().getNombre() + " ya está reservada de "
                        + ajustarHora(rsva2.getHoraInicio()) + " a " + ajustarHora(rsva2.getHoraFin()) + ".";
            }
        }
        
        DetalleServicio[] detalles = ref.getDetalles();
        for (int i=0;i<detalles.length;i++) // verificar si hay stock de servicios y/o paquetes
        {
            if (detalles[i] == null || detalles[i].getItem() == null)
            {
                return "Hay un servicio o paquete vacío en la lista.";
            }
            String nombre = detalles[i].getItem().getNombre();
            int cantidad = detalles[i].getCantidad();
            if (cantidad <= 0)
            {
                return "La cantidad de [" + nombre + "] debe ser mayor a 0.";
            }
            if (!detalles[i].getItem().stockDispo(cantidad))
            {
                return "No hay stock suficiente de [" + nombre + "] para la cantidad solicitada (" + cantidad + ").";
            }
        }
        return null;
    }
    
    public Reserva buscarPorNumero(int numero)
    {
        for (int i=0;i<conta;i++)
        {
            if (reservas[i].getNumero() == numero)
            {
                return reservas[i];
            }
        }
        return null;
    }
    
    private String ajustarHora(int h)
    {
        if (h < 10)
        {
            return "0" + h + ":00";
        }
        return h + ":00";
    }
    
    
}
