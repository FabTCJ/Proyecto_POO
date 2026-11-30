package rf07_Facturacion;

/**
 *
 * @author diego
 */
import rf05_Reservas.Reserva;



public class Factura extends Comprobante {

    private String ruc;
    private String razonSocial;

    public Factura(int numeroCorrelativo, String codigoComprobante, String fechaEmision,
                   Reserva reserva, double montoAlquiler, double descuentoJugadorFrecuente,
                   double montoServicios, double cargosIncidencia, double adelantoDescontado,
                   String ruc, String razonSocial) {
        super(numeroCorrelativo, codigoComprobante, fechaEmision, reserva,
                montoAlquiler, descuentoJugadorFrecuente, montoServicios,
                cargosIncidencia, adelantoDescontado);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    public String getRuc() {
        return ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    @Override
    public String VerInfo() {
        return "=== FACTURA ELECTRÓNICA ===\n"
                + super.VerInfo()
                + "\nRUC: " + ruc + "\nRazón Social: " + razonSocial;
    }
}
