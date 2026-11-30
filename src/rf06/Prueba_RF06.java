/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rf06;

import rf01_personal.EncargadoCancha;
import rf01_personal.Recepcionista;
import rf02_canchas.Cancha;
import rf02_canchas.CanchaFutbol5;
import rf03_jugadores.Jugador;
import rf03_jugadores.Regular;
import rf05_Reservas.DetalleServicio;
import rf05_Reservas.GestorReservas;
import rf05_Reservas.Reserva;

public class Prueba_RF06
{
    public static void main(String[] args)
    {
        Recepcionista recep = new Recepcionista("12345678", "Ana", "Torres", "atorres", "1234");
        EncargadoCancha encargado = new EncargadoCancha("87654321", "Luis", "Rojas", "lrojas", "1234");
        Cancha f5 = new CanchaFutbol5(1, "F5-01", 10, 40);
        Jugador titular = new Regular(11111111, "Carlos", "Mena", "987654321", "carlos@mail.com");
        Jugador[] participantes = { titular, new Regular(22222222, "Diana", "Ruiz", "987111222", "diana@mail.com") };

        // ---------- 1. Estado inicial ----------
        System.out.println("=== 1. Reserva recien creada ===");
        Reserva r1 = nueva(titular, f5, "05/12/2026", 18, 2, participantes, recep);
        comprobar("Queda Pendiente", r1.getEstado() == Reserva.PENDIENTE);
        comprobar("El historial ya tiene 1 registro (creacion)", r1.getCantidadCambios() == 1);
        comprobar("Sin adelanto todavia", r1.getAdelanto() == 0 && r1.getEstadoAdelanto().equals("Sin adelanto"));
        comprobar("Cancha Disponible", f5.getEstadoCancha() == 1);

        // ---------- 2. Saltos de estado no permitidos ----------
        System.out.println("\n=== 2. Saltos no permitidos ===");
        mostrar(r1.iniciar(encargado, "05/12/2026 18:00"));
        comprobar("No se puede iniciar una Pendiente", r1.getEstado() == Reserva.PENDIENTE);
        mostrar(r1.finalizar(encargado, "05/12/2026 20:00"));
        comprobar("No se puede finalizar una Pendiente", r1.getEstado() == Reserva.PENDIENTE);

        // ---------- 3. Confirmar ----------
        System.out.println("\n=== 3. Confirmacion (Recepcionista, adelanto 50%) ===");
        mostrar(r1.confirmar(encargado, "04/12/2026 15:00"));
        comprobar("El Encargado NO puede confirmar", r1.getEstado() == Reserva.PENDIENTE);
        mostrar(r1.confirmar(null, "04/12/2026 15:00"));
        comprobar("Sin empleado tampoco", r1.getEstado() == Reserva.PENDIENTE);
        mostrar(r1.confirmar(recep, "04/12/2026 15:00"));
        comprobar("El Recepcionista confirma", r1.getEstado() == Reserva.CONFIRMADA);
        comprobar("Alquiler 18:00-20:00 = 44 + 44 = 88", casiIgual(r1.calcularAlquiler(), 88));
        comprobar("Adelanto = 50% = 44", casiIgual(r1.getAdelanto(), 44));
        comprobar("Adelanto en estado Pagado", r1.getEstadoAdelanto().equals("Pagado"));
        mostrar(r1.confirmar(recep, "04/12/2026 15:05"));
        comprobar("No se puede confirmar dos veces", r1.getCantidadCambios() == 2);

        // ---------- 4. Iniciar ----------
        System.out.println("\n=== 4. Inicio del partido (Encargado) ===");
        mostrar(r1.iniciar(recep, "05/12/2026 18:00"));
        comprobar("El Recepcionista NO puede iniciar", r1.getEstado() == Reserva.CONFIRMADA);
        mostrar(r1.iniciar(encargado, "05/12/2026 18:00"));
        comprobar("El Encargado inicia: reserva En Juego", r1.getEstado() == Reserva.EN_JUEGO);
        comprobar("La cancha pasa a Ocupada", f5.getEstadoCancha() == 2);
        mostrar(r1.cancelar(recep, "05/12/2026 18:10"));
        comprobar("No se puede cancelar una reserva En Juego", r1.getEstado() == Reserva.EN_JUEGO);

        // ---------- 5. Finalizar ----------
        System.out.println("\n=== 5. Cierre ===");
        mostrar(r1.finalizar(encargado, "05/12/2026 20:00"));
        comprobar("Reserva Finalizada", r1.getEstado() == Reserva.FINALIZADA);
        comprobar("La cancha vuelve a Disponible", f5.getEstadoCancha() == 1);

        // ---------- 6. Finalizada no se modifica ----------
        System.out.println("\n=== 6. Reserva Finalizada no vuelve a modificarse ===");
        mostrar(r1.cancelar(recep, "05/12/2026 20:10"));
        comprobar("No se puede cancelar", r1.getEstado() == Reserva.FINALIZADA);
        mostrar(r1.confirmar(recep, "05/12/2026 20:10"));
        mostrar(r1.iniciar(encargado, "05/12/2026 20:10"));
        comprobar("El historial sigue con 4 registros", r1.getCantidadCambios() == 4);

        // ---------- 7. Historial ----------
        System.out.println("\n=== 7. Historial de la reserva ===");
        System.out.println(r1.verHistorial());
        comprobar("4 cambios: creada, confirmada, en juego, finalizada", r1.getHistorial().length == 4);
        comprobar("El ultimo cambio lo hizo Luis Rojas", r1.getHistorial()[3].getResponsable().equals("Luis Rojas"));

        // ---------- 8. Cancelacion con 24 h o mas ----------
        System.out.println("\n=== 8. Cancelacion con anticipacion ===");
        Reserva r2 = nueva(titular, f5, "05/12/2026", 19, 2, participantes, recep);
        r2.confirmar(recep, "01/12/2026 10:00");
        mostrar(r2.cancelar(recep, "04/12/2026 18:00"));
        comprobar("Cancelada", r2.getEstado() == Reserva.CANCELADA);
        comprobar("25 h antes: adelanto Devuelto", r2.isAdelantoDevuelto() && r2.getEstadoAdelanto().equals("Devuelto"));

        Reserva r3 = nueva(titular, f5, "05/12/2026", 19, 2, participantes, recep);
        r3.confirmar(recep, "01/12/2026 10:00");
        mostrar(r3.cancelar(recep, "04/12/2026 19:00"));
        comprobar("Justo 24 h antes: adelanto Devuelto", r3.isAdelantoDevuelto());

        // ---------- 9. Cancelacion con menos de 24 h ----------
        System.out.println("\n=== 9. Cancelacion tardia ===");
        Reserva r4 = nueva(titular, f5, "05/12/2026", 19, 2, participantes, recep);
        r4.confirmar(recep, "01/12/2026 10:00");
        mostrar(r4.cancelar(recep, "04/12/2026 19:01"));
        comprobar("23 h 59 min antes: adelanto Retenido", r4.isAdelantoRetenido() && r4.getEstadoAdelanto().equals("Retenido"));
        Reserva r5 = nueva(titular, f5, "05/12/2026", 19, 2, participantes, recep);
        r5.confirmar(recep, "01/12/2026 10:00");
        mostrar(r5.cancelar(recep, "05/12/2026 10:00"));
        comprobar("9 h antes: adelanto Retenido", r5.isAdelantoRetenido() && !r5.isAdelantoDevuelto());

        // ---------- 10. Cancelar una Pendiente ----------
        System.out.println("\n=== 10. Cancelar una reserva Pendiente ===");
        Reserva r6 = nueva(titular, f5, "05/12/2026", 10, 1, participantes, recep);
        mostrar(r6.cancelar(recep, "05/12/2026 09:00"));
        comprobar("Cancelada y sin adelanto que devolver ni retener", r6.getEstado() == Reserva.CANCELADA && !r6.isAdelantoDevuelto() && !r6.isAdelantoRetenido());
        mostrar(r6.confirmar(recep, "05/12/2026 09:05"));
        comprobar("Una Cancelada no se puede confirmar", r6.getEstado() == Reserva.CANCELADA);

        // ---------- 11. Formato de fecha invalido ----------
        System.out.println("\n=== 11. Fecha y hora con formato incorrecto ===");
        Reserva r7 = nueva(titular, f5, "05/12/2026", 19, 2, participantes, recep);
        r7.confirmar(recep, "01/12/2026 10:00");
        mostrar(r7.cancelar(recep, "ayer"));
        comprobar("No cambia el estado (sigue Confirmada)", r7.getEstado() == Reserva.CONFIRMADA && !r7.isAdelantoDevuelto() && !r7.isAdelantoRetenido());

        // ---------- 12. Arreglos null ----------
        System.out.println("\n=== 12. Reserva con participantes y servicios null ===");
        Reserva r8 = new Reserva(titular, f5, "06/12/2026", 10, 1, null, null, recep);
        comprobar("participantes queda vacio, no null", r8.getParticipantes() != null && r8.getParticipantes().length == 0);
        comprobar("detalles queda vacio, no null", r8.getDetalles() != null && r8.getDetalles().length == 0);

        // ---------- 13. Con el gestor de reservas ----------
        System.out.println("\n=== 13. Los cambios se ven en la reserva guardada en el gestor ===");
        GestorReservas gestor = new GestorReservas(5);
        Reserva r9 = nueva(titular, f5, "07/12/2026", 20, 1, participantes, recep);
        String error = gestor.CrearReserva(r9);
        comprobar("El gestor la registra", error == null);
        Reserva guardada = gestor.buscarPorNumero(r9.getNumero());
        guardada.confirmar(recep, "06/12/2026 12:00");
        comprobar("La reserva del gestor queda Confirmada", gestor.buscarPorNumero(r9.getNumero()).getEstado() == Reserva.CONFIRMADA);
        comprobar("Es el mismo objeto (no una copia)", guardada == r9);
    }

    // Arma una reserva sin servicios
    private static Reserva nueva(Jugador titular, Cancha cancha, String fecha, int hora, int duracion,
                                 Jugador[] participantes, Recepcionista recep)
    {
        return new Reserva(titular, cancha, fecha, hora, duracion, participantes, new DetalleServicio[0], recep);
    }

    // Los double no se comparan con == exacto; se acepta una diferencia minima
    private static boolean casiIgual(double a, double b)
    {
        return Math.abs(a - b) < 0.001;
    }

    // Imprime OK o FALLO segun la condicion
    private static void comprobar(String prueba, boolean condicion)
    {
        if (condicion)
        {
            System.out.println("   OK     - " + prueba);
        }
        else
        {
            System.out.println("   FALLO  - " + prueba);
        }
    }

    // Muestra el mensaje que veria el usuario
    private static void mostrar(String mensaje)
    {
        System.out.println("   Mensaje: " + mensaje);
    }
}
