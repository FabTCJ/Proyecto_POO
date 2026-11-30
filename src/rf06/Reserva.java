package rf06

/**
 *
 * @author diego
 */
import rf01_personal.Empleado;
import rf02_canchas.Cancha;
import rf03_jugadores.Jugador;
import rf05_Reservas.DetalleServicio;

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
    
  // --- Atributos mínimos para RF06 ---
    private CambioEstadoReserva[] historial = new CambioEstadoReserva[30]; // Guarda el historial de cambios
    private int cantidadCambios = 0; // Lleva la cuenta de cuántos cambios se han guardado

// --- Llama a este método al final del constructor de Reserva para guardar el estado inicial ---
public void registrarEstadoInicial() {
    if (cantidadCambios == 0) {
        agregarCambio("Registro", "Ninguno", getEstadoTexto(), "Sistema", "Reserva creada");
    }
}

// Verifica  si la reserva ya termino  (cancelada o finalizada ) para bloquear modificacion  
private boolean estaBloqueada()
{
    if(this.estado == FINALIZADA){
    return true;
    }
    if(this.estado == CANCELADA){
    return false;
    }
    return false;
}

// Agrega un nuevo objeto CambioEstadoReserva al arreglo historial
private void agregarCambio(String fechaHora, String anterior, String nuevo,String responsable, String detalle) {
    if (cantidadCambios < historial.length) {
        historial[cantidadCambios] = new CambioEstadoReserva(fechaHora, anterior, nuevo, responsable, detalle);
        cantidadCambios++;
    }
}

// cambia el estado de la reserva y actualiza la cancha de forma coherente
public String cambiarEstado(int nuevoEstado, Empleado responsable, String fechaHora, String detalleExtra) {
    // Regla una reserva Cancelada o Finalizada no puede volver a modificarse
    if (estaBloqueada()) {
        return "No se puede modificar: la reserva está " + getEstadoTexto() + ".";
    }

    // Evita guardar un cambio si ya tiene ese mismo estado
    if (this.estado == nuevoEstado) {
        return "La reserva ya se encuentra en estado " + getEstadoTexto() + ".";
    }

    String anterior = getEstadoTexto();
    this.estado = nuevoEstado; // Actualiza el estado actual de la reserva

    // Sincroniza el estado de la cancha con el nuevo estado de la reserva
    if (cancha != null) 
    {
        if (nuevoEstado == EN_JUEGO) 
        {
            cancha.setEstadoCancha(2); // 2 = Ocupada
        } 
        if (nuevoEstado == FINALIZADA ) 
        {
            if (cancha.getEstadoCancha() == 2) {
                cancha.setEstadoCancha(1); // 1 = Disponible
            }
        }
        if (nuevoEstado == CANCELADA ) 
        {
            if (cancha.getEstadoCancha() == 2) {
                cancha.setEstadoCancha(1); // 1 = Disponible
            }
        }
    }

    String nombreResp = "Sistema";
    if (responsable != null) {
        nombreResp = responsable.getNombres(); // Cambia a getNombre() si tu Empleado usa ese getter
    }

    agregarCambio(fechaHora, anterior, getEstadoTexto(), nombreResp, detalleExtra);
    return "Estado actualizado a " + getEstadoTexto() + ".";
}

public CambioEstadoReserva[] getHistorial() {
    return historial;
}

public int getCantidadCambios() {
    return cantidadCambios;
}

// Recorre el arreglo historial y arma el texto completo de cambios
public String verHistorial() {
    if (cantidadCambios == 0) {
        return "Sin cambios registrados.";
    }
    String texto = "";
    for (int i = 0; i < cantidadCambios; i++) {
        texto = texto + historial[i].VerInfo() + "\n";
    }
    return texto;
}
    
    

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
