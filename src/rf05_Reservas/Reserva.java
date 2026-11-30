/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rf05_Reservas;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import rf01_personal.Empleado;
import rf02_canchas.Cancha;
import rf03_jugadores.Jugador;

/**
 * Reserva de una cancha (RF05) con su flujo de estados e historial (RF06).
 * Las fechas se escriben como texto: "dd/MM/yyyy" para la fecha y "dd/MM/yyyy HH:mm" para fecha y hora.
 */
public class Reserva
{
    public static final int PENDIENTE = 1;
    public static final int CONFIRMADA = 2;
    public static final int EN_JUEGO = 3;
    public static final int FINALIZADA = 4;
    public static final int CANCELADA = 5;

    private static final String FORMATO = "dd/MM/yyyy HH:mm";
    private static final double PORCENTAJE_ADELANTO = 0.50;   // RF06: adelanto del 50% del alquiler
    private static final int HORAS_PARA_DEVOLVER = 24;        // RF06: cancelacion con 24 horas o mas

    private int numero, duracion, horaInicio, estado;
    private String fecha;
    private Jugador titular;
    private Jugador[] participantes;
    private Cancha cancha;
    private Empleado registradoPor; // parte del Recepcionista
    private DetalleServicio[] detalles;

    // --- RF06 ---
    private double adelanto;
    private boolean adelantoDevuelto;
    private boolean adelantoRetenido;
    private CambioEstadoReserva[] historial = new CambioEstadoReserva[20];
    private int cantidadCambios = 0;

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
        this.adelanto = 0;
        this.adelantoDevuelto = false;
        this.adelantoRetenido = false;

        // Si llegan null se guardan como arreglos vacios; el gestor es quien rechaza la reserva.
        if (participantes == null)
        {
            participantes = new Jugador[0];
        }
        this.participantes = new Jugador[participantes.length];
        for (int i=0;i<participantes.length;i++)
        {
            this.participantes[i] = participantes[i];
        }

        if (detalles == null)
        {
            detalles = new DetalleServicio[0];
        }
        this.detalles = new DetalleServicio[detalles.length];
        for (int i=0;i<detalles.length;i++)
        {
            this.detalles[i] = detalles[i];
        }

        registrarEstadoInicial();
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

    public double getAdelanto() {
        return adelanto;
    }

    public boolean isAdelantoDevuelto() {
        return adelantoDevuelto;
    }

    public boolean isAdelantoRetenido() {
        return adelantoRetenido;
    }

    public int getCantidadCambios() {
        return cantidadCambios;
    }

    // Copia del historial solo con los cambios registrados (sin nulls)
    public CambioEstadoReserva[] getHistorial() {
        CambioEstadoReserva[] copia = new CambioEstadoReserva[cantidadCambios];
        for (int i=0;i<cantidadCambios;i++)
        {
            copia[i] = historial[i];
        }
        return copia;
    }


    // ------------------- Métodos de la reserva (RF05) ---------------------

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


    // ------------------- Flujo de estados (RF06) ---------------------
    // Cada metodo devuelve un mensaje que la ventana puede mostrar tal cual.
    // Si el cambio no se pudo hacer, la reserva queda exactamente como estaba.

    // Confirmacion: el Recepcionista registra el adelanto del 50% y la reserva pasa a Confirmada
    public String confirmar(Empleado responsable, String fechaHora)
    {
        if (estaBloqueada())
        {
            return mensajeBloqueada();
        }
        if (responsable == null || !responsable.puedeGestionarReservas())
        {
            return "Su rol no tiene permiso para confirmar reservas.";
        }
        if (estado != PENDIENTE)
        {
            return "Solo se puede confirmar una reserva Pendiente (estado actual: " + getEstadoTexto() + ").";
        }

        this.adelanto = calcularAdelantoRequerido();
        cambiarEstado(CONFIRMADA, responsable, fechaHora, "Adelanto del 50% registrado: S/ " + adelanto);
        return "Reserva confirmada. Adelanto registrado: S/ " + adelanto + ".";
    }

    // Inicio del partido: el Encargado de Cancha registra el ingreso; la reserva pasa a En Juego y la cancha a Ocupada
    public String iniciar(Empleado responsable, String fechaHora)
    {
        if (estaBloqueada())
        {
            return mensajeBloqueada();
        }
        if (responsable == null || !responsable.puedeOperarPartidos())
        {
            return "Su rol no tiene permiso para iniciar partidos.";
        }
        if (estado != CONFIRMADA)
        {
            return "Solo se puede iniciar una reserva Confirmada (estado actual: " + getEstadoTexto() + ").";
        }

        cambiarEstado(EN_JUEGO, responsable, fechaHora, "Ingreso de jugadores");
        cancha.setEstadoCancha(2); // 2 = Ocupada
        return "Partido iniciado. La cancha " + cancha.getNombre() + " está Ocupada.";
    }

    // Cierre: el Encargado registra la finalizacion; la reserva pasa a Finalizada y la cancha vuelve a Disponible
    public String finalizar(Empleado responsable, String fechaHora)
    {
        if (estaBloqueada())
        {
            return mensajeBloqueada();
        }
        if (responsable == null || !responsable.puedeOperarPartidos())
        {
            return "Su rol no tiene permiso para finalizar partidos.";
        }
        if (estado != EN_JUEGO)
        {
            return "Solo se puede finalizar una reserva En Juego (estado actual: " + getEstadoTexto() + ").";
        }

        cambiarEstado(FINALIZADA, responsable, fechaHora, "Cierre del partido");
        if (cancha.getEstadoCancha() == 2) // solo si estaba Ocupada (no pisa un Mantenimiento)
        {
            cancha.setEstadoCancha(1); // 1 = Disponible
        }
        return "Reserva finalizada. La cancha " + cancha.getNombre() + " está Disponible.";
    }

    // Cancelacion: con 24 horas o mas de anticipacion se devuelve el adelanto; si no, queda retenido.
    // fechaHoraActual va en formato dd/MM/yyyy HH:mm
    public String cancelar(Empleado responsable, String fechaHoraActual)
    {
        if (estaBloqueada())
        {
            return mensajeBloqueada();
        }
        if (responsable == null || !responsable.puedeGestionarReservas())
        {
            return "Su rol no tiene permiso para cancelar reservas.";
        }
        if (estado == EN_JUEGO)
        {
            return "No se puede cancelar una reserva En Juego.";
        }

        String detalle = "Cancelada sin adelanto registrado";
        if (estado == CONFIRMADA) // solo las confirmadas tienen adelanto pagado
        {
            LocalDateTime ahora = leerFechaHora(fechaHoraActual);
            LocalDateTime inicio = leerFechaHora(fecha + " " + horaTexto(horaInicio));
            if (ahora == null || inicio == null)
            {
                return "No se pudo calcular la anticipación: use el formato dd/MM/yyyy HH:mm.";
            }

            long horas = Duration.between(ahora, inicio).toHours();
            if (horas >= HORAS_PARA_DEVOLVER)
            {
                adelantoDevuelto = true;
                detalle = "Cancelada con " + horas + " h de anticipación: se devuelve el adelanto de S/ " + adelanto;
            }
            else
            {
                adelantoRetenido = true;
                detalle = "Cancelada con menos de 24 h de anticipación: el adelanto de S/ " + adelanto + " queda retenido";
            }
        }

        cambiarEstado(CANCELADA, responsable, fechaHoraActual, detalle);
        return "Reserva cancelada. " + detalle + ".";
    }

    // El adelanto es el 50% del alquiler
    public double calcularAdelantoRequerido()
    {
        return calcularAlquiler() * PORCENTAJE_ADELANTO;
    }

    public String getEstadoAdelanto()
    {
        if (adelanto == 0)
        {
            return "Sin adelanto";
        }
        if (adelantoDevuelto)
        {
            return "Devuelto";
        }
        if (adelantoRetenido)
        {
            return "Retenido";
        }
        return "Pagado";
    }

    // Recorre el historial y arma el texto con todos los cambios
    public String verHistorial()
    {
        if (cantidadCambios == 0)
        {
            return "Sin cambios registrados.";
        }
        String texto = "";
        for (int i=0;i<cantidadCambios;i++)
        {
            texto = texto + historial[i].VerInfo() + "\n\n";
        }
        return texto;
    }

    // Guarda el primer registro del historial (ya lo llama el constructor; si se llama otra vez no repite)
    public void registrarEstadoInicial()
    {
        if (cantidadCambios == 0)
        {
            String ahora = LocalDateTime.now().format(DateTimeFormatter.ofPattern(FORMATO));
            agregarCambio(ahora, "Ninguno", getEstadoTexto(), nombreDe(registradoPor), "Reserva creada");
        }
    }


    // ------------------- Apoyo interno ---------------------

    // Una reserva Cancelada o Finalizada ya no puede modificarse
    private boolean estaBloqueada()
    {
        return estado == FINALIZADA || estado == CANCELADA;
    }

    private String mensajeBloqueada()
    {
        return "No se puede modificar: la reserva está " + getEstadoTexto() + ".";
    }

    private void cambiarEstado(int nuevoEstado, Empleado responsable, String fechaHora, String detalle)
    {
        String anterior = getEstadoTexto();
        this.estado = nuevoEstado;
        agregarCambio(fechaHora, anterior, getEstadoTexto(), nombreDe(responsable), detalle);
    }

    private void agregarCambio(String fechaHora, String anterior, String nuevo, String responsable, String detalle)
    {
        if (cantidadCambios < historial.length)
        {
            historial[cantidadCambios] = new CambioEstadoReserva(fechaHora, anterior, nuevo, responsable, detalle);
            cantidadCambios++;
        }
    }

    private String nombreDe(Empleado e)
    {
        if (e == null)
        {
            return "Sistema";
        }
        return e.getNombreCompleto();
    }

    // 8 -> "08:00", 19 -> "19:00"
    private String horaTexto(int h)
    {
        if (h < 10)
        {
            return "0" + h + ":00";
        }
        return h + ":00";
    }

    // Convierte "dd/MM/yyyy HH:mm" a fecha y hora. Si el texto no tiene ese formato devuelve null.
    private LocalDateTime leerFechaHora(String texto)
    {
        if (texto == null)
        {
            return null;
        }
        try
        {
            return LocalDateTime.parse(texto, DateTimeFormatter.ofPattern(FORMATO));
        }
        catch (DateTimeParseException e)
        {
            return null;
        }
    }

}
