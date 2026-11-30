package rf07_Facturacion;

/**
 *
 * @author diego
 */
import rf02_canchas.Cancha;
import rf02_canchas.CanchaFutbol5;
import rf03_jugadores.Frecuente;
import rf03_jugadores.Jugador;
import rf03_jugadores.Regular;
import rf05_Reservas.DetalleServicio;
import rf05_Reservas.Reserva;

// Prueba de RF07 usando CanchaFutbol5 real y comparando Frecuente vs Regular
public class Prueba_RF07 {

    public static void main(String[] args) {
        // Cancha real del paquete rf02_canchas (recargo 10% desde las 18:00)
        Cancha cancha1 = new CanchaFutbol5(101, "Cancha Fútbol 5 - A", 10, 100.0);

        // 1. Jugador Frecuente vs Jugador Regular
        Jugador jugadorFrecuente = new Frecuente(
                44556677, "Carlos", "Mendoza", "999111222", "carlos@correo.com"
        );
        Jugador jugadorRegular = new Regular(
                88990011, "Lucía", "Ramos", "999333444", "lucia@correo.com"
        );

        // Reserva con jugador FRECUENTE (hora 18, duración 2 horas)
        Reserva reservaFrecuente = new Reserva(
                jugadorFrecuente, cancha1, "30/11/2026", 18, 2,
                new Jugador[0], new DetalleServicio[0], null
        );
        reservaFrecuente.setNumero(1);

        // Reserva con jugador REGULAR (misma cancha, horario y duración)
        Reserva reservaRegular = new Reserva(
                jugadorRegular, cancha1, "30/11/2026", 18, 2,
                new Jugador[0], new DetalleServicio[0], null
        );
        reservaRegular.setNumero(2);

        GestorFacturacion gestor = new GestorFacturacion();

        double alquilerFreq = reservaFrecuente.calcularAlquiler();
        double descFreq = gestor.calcularDescuentoJugador(reservaFrecuente, alquilerFreq);

        double alquilerReg = reservaRegular.calcularAlquiler();
        double descReg = gestor.calcularDescuentoJugador(reservaRegular, alquilerReg);

        System.out.println("=== COMPARACIÓN FRECUENTE VS REGULAR ===");
        System.out.println("Jugador Frecuente -> Alquiler: S/ " + alquilerFreq + " | Descuento: S/ " + descFreq);
        System.out.println("Jugador Regular   -> Alquiler: S/ " + alquilerReg + " | Descuento: S/ " + descReg);

        // 2. Emitir Boleta para la reserva del jugador frecuente
        Boleta boleta1 = gestor.emitirBoleta(
                reservaFrecuente, "30/11/2026", 10.0, 50.0,
                "Carlos Mendoza", "44556677"
        );
        System.out.println("\n" + boleta1.VerInfo());

        // 3. Intento de Factura sin RUC ni Razón Social (debe ser rechazada / null)
        Factura facturaInvalida = gestor.emitirFactura(
                reservaRegular, "30/11/2026", 0.0, 40.0, "", ""
        );
        System.out.println("\n=== INTENTO FACTURA SIN RUC / RAZÓN SOCIAL ===");
        if (facturaInvalida == null) {
            System.out.println("Error: para emitir Factura se exige RUC y Razón Social.");
        }

        // 4. Factura válida con RUC y Razón Social para la reserva del jugador regular
        Factura facturaValida = gestor.emitirFactura(
                reservaRegular, "30/11/2026", 0.0, 40.0,
                "20601234567", "Deportes Sur S.A.C."
        );
        System.out.println("\n");
        if (facturaValida != null) {
            System.out.println(facturaValida.VerInfo());
        }
    }
}
