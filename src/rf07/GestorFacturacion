package rf07_Facturacion;

import rf03_jugadores.Jugador;
import rf05_Reservas.DetalleServicio;
import rf05_Reservas.Reserva;


public class GestorFacturacion {

    private int correlativoActual;

    public GestorFacturacion() {
        this.correlativoActual = 0;
    }

    public double calcularTotalServicios(Reserva reserva) {
        if (reserva == null) {
            return 0;
        }
        if (reserva.getDetalles() == null) {
            return 0;
        }

        double totalServicios = 0;
        DetalleServicio[] lista = reserva.getDetalles();

        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null) {
                totalServicios = totalServicios + lista[i].getSubtotal();
            }
        }

        return totalServicios;
    }

    public double calcularDescuentoJugador(Reserva reserva, double montoAlquiler) {
        if (reserva == null) {
            return 0;
        }
        if (reserva.getTitular() == null) {
            return 0;
        }

        Jugador titular = reserva.getTitular();
        if (titular.esFrecuente()) {
            return titular.calcularDescuento(montoAlquiler);
        }

        return 0;
    }

    public Boleta emitirBoleta(Reserva reserva, String fechaEmision,
                               double cargosIncidencia, double adelantoPagado,
                               String nombreCliente, String documento) {
        correlativoActual++;
        String codigo = "B001-" + correlativoActual;

        double alquiler = reserva.calcularAlquiler();
        double descuento = calcularDescuentoJugador(reserva, alquiler);
        double servicios = calcularTotalServicios(reserva);

        Boleta boletaEmitida = new Boleta(
                correlativoActual,
                codigo,
                fechaEmision,
                reserva,
                alquiler,
                descuento,
                servicios,
                cargosIncidencia,
                adelantoPagado,
                nombreCliente,
                documento
        );

        return boletaEmitida;
    }

    public Factura emitirFactura(Reserva reserva, String fechaEmision,
                                 double cargosIncidencia, double adelantoPagado,
                                 String ruc, String razonSocial) {
        if (ruc == null) {
            return null;
        }
        if (ruc.length() == 0) {
            return null;
        }
        if (razonSocial == null) {
            return null;
        }
        if (razonSocial.length() == 0) {
            return null;
        }

        correlativoActual++;
        String codigo = "F001-" + correlativoActual;

        double alquiler = reserva.calcularAlquiler();
        double descuento = calcularDescuentoJugador(reserva, alquiler);
        double servicios = calcularTotalServicios(reserva);

        Factura facturaEmitida = new Factura(
                correlativoActual,
                codigo,
                fechaEmision,
                reserva,
                alquiler,
                descuento,
                servicios,
                cargosIncidencia,
                adelantoPagado,
                ruc,
                razonSocial
        );

        return facturaEmitida;
    }
}
