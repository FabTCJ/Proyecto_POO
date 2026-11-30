/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rf05_Reservas;

/**
 * Un registro del historial de una reserva (RF06):
 * cuando cambio de estado, de cual a cual, quien lo hizo y por que.
 */
public class CambioEstadoReserva
{
    private String fechaHora;
    private String estadoAnterior;
    private String estadoNuevo;
    private String responsable;
    private String detalle;

    public CambioEstadoReserva(String fechaHora, String estadoAnterior, String estadoNuevo, String responsable, String detalle)
    {
        this.fechaHora = fechaHora;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.responsable = responsable;
        this.detalle = detalle;
    }

    // ----------------- Getters y setters ---------------------------

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(String estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public String getEstadoNuevo() {
        return estadoNuevo;
    }

    public void setEstadoNuevo(String estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    // ----------------- Ver informacion ---------------------------

    public String VerInfo()
    {
        return "Fecha y hora: " + fechaHora +
                "\nEstado anterior: " + estadoAnterior +
                "\nEstado nuevo: " + estadoNuevo +
                "\nResponsable: " + responsable +
                "\nDetalle: " + detalle;
    }

    @Override
    public String toString()
    {
        return fechaHora + " | " + estadoAnterior + " -> " + estadoNuevo + " | " + responsable + " | " + detalle;
    }
}
