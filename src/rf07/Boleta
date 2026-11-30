package rf07_Facturacion;

//diego

import rf05_Reservas.Reserva;

public class Boleta extends Comprobante {

    private String nombreCliente;
    private String documento;

    public Boleta(int numeroCorrelativo, String codigoComprobante, String fechaEmision,
                  Reserva reserva, double montoAlquiler, double descuentoJugadorFrecuente,
                  double montoServicios, double cargosIncidencia, double adelantoDescontado,
                  String nombreCliente, String documento) {
        super(numeroCorrelativo, codigoComprobante, fechaEmision, reserva,
                montoAlquiler, descuentoJugadorFrecuente, montoServicios,
                cargosIncidencia, adelantoDescontado);
        this.nombreCliente = nombreCliente;
        this.documento = documento;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getDocumento() {
        return documento;
    }

    @Override
    public String VerInfo() {
        return "=== BOLETA ELECTRÓNICA ===\n"
                + super.VerInfo()
                + "\nCliente: " + nombreCliente + " | Doc: " + documento;
    }
}
