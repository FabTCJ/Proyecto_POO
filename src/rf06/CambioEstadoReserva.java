package PREGUNTARF06;

/**
 *
 * @author diego
 */
public class CambioEstadoReserva 
{
   private String fechaHora;
    private String estadoAnterior;
    private String estadoNuevo;
    private String responsable;
    private String detalle;
    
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

    //getter y setters
    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public CambioEstadoReserva(String fechaHora, String estadoAnterior, String estadoNuevo, String responsable, String detalle) {
        this.fechaHora = fechaHora;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.responsable = responsable;
        this.detalle = detalle;
    }
    //ver informacion
    
    public String VerInfo() 
    {
        return "fecha hora:"+ fechaHora +
                "\nestado anterior: " + estadoAnterior +
                "\nestado nuevo: " + estadoNuevo +
                "'nresponsable: " + responsable +
                "\ndetalle: " + detalle;
    }

}
