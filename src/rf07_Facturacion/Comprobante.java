package rf07_Facturacion;

import rf05_Reservas.Reserva;

public class Comprobante {

    private int numeroCorrelativo;
    private String codigoComprobante;
    private String fechaEmision;
    private Reserva reserva;

    private double montoAlquiler;
    private double descuentoJugadorFrecuente;
    private double montoServicios;
    private double cargosIncidencia;

    private double subtotal;
    private double igv;
    private double total;
    private double adelantoDescontado;
    private double saldoAPagar;

    public Comprobante(int numeroCorrelativo, String codigoComprobante, String fechaEmision,
                       Reserva reserva, double montoAlquiler, double descuentoJugadorFrecuente,
                       double montoServicios, double cargosIncidencia, double adelantoDescontado) {
        this.numeroCorrelativo = numeroCorrelativo;
        this.codigoComprobante = codigoComprobante;
        this.fechaEmision = fechaEmision;
        this.reserva = reserva;
        this.montoAlquiler = montoAlquiler;
        this.descuentoJugadorFrecuente = descuentoJugadorFrecuente;
        this.montoServicios = montoServicios;
        this.cargosIncidencia = cargosIncidencia;
        this.adelantoDescontado = adelantoDescontado;
        calcularCuenta();
    }

    // Calcula subtotal, IGV (18%), total y saldo a pagar descontando el adelanto
    public void calcularCuenta() {
        double alquilerNeto = montoAlquiler - descuentoJugadorFrecuente;
        if (alquilerNeto < 0) {
            alquilerNeto = 0;
        }
        this.subtotal = alquilerNeto + montoServicios + cargosIncidencia;
        this.igv = this.subtotal * 0.18;
        this.total = this.subtotal + this.igv;

        this.saldoAPagar = this.total - this.adelantoDescontado;
        if (this.saldoAPagar < 0) {
            this.saldoAPagar = 0;
        }
    }

    public int getNumeroCorrelativo() {
        return numeroCorrelativo;
    }

    public String getCodigoComprobante() {
        return codigoComprobante;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public double getMontoAlquiler() {
        return montoAlquiler;
    }

    public double getDescuentoJugadorFrecuente() {
        return descuentoJugadorFrecuente;
    }

    public double getMontoServicios() {
        return montoServicios;
    }

    public double getCargosIncidencia() {
        return cargosIncidencia;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getIgv() {
        return igv;
    }

    public double getTotal() {
        return total;
    }

    public double getAdelantoDescontado() {
        return adelantoDescontado;
    }

    public double getSaldoAPagar() {
        return saldoAPagar;
    }

    public String VerInfo() {
        return "Comprobante Nro.: " + codigoComprobante
                + "\nFecha Emisión: " + fechaEmision
                + "\nAlquiler Cancha: S/ " + montoAlquiler
                + "\nDescuento Jugador Frecuente: -S/ " + descuentoJugadorFrecuente
                + "\nServicios y Paquetes: S/ " + montoServicios
                + "\nCargos por Incidencias: S/ " + cargosIncidencia
                + "\nSubtotal: S/ " + subtotal
                + "\nIGV (18%): S/ " + igv
                + "\nTotal: S/ " + total
                + "\nAdelanto Descontado: -S/ " + adelantoDescontado
                + "\nSaldo a Pagar: S/ " + saldoAPagar;
    }
}
