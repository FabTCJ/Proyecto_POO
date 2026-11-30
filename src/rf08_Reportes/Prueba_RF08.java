package rf08_Reportes;
//diego


import rf02_canchas.Cancha;
import rf02_canchas.CanchaFutbol5;
import rf03_jugadores.Frecuente;
import rf03_jugadores.Jugador;
import rf03_jugadores.Regular;
import rf05_Reservas.DetalleServicio;
import rf05_Reservas.Reserva;

public class Prueba_RF08 {

    public static void main(String[] args) {
        Cancha cancha1 = new CanchaFutbol5(101, "Cancha Futbol 5 - A", 10, 100.0);
        Cancha[] canchas = new Cancha[1];
        canchas[0] = cancha1;

        Jugador j1 = new Frecuente(44556677, "Carlos", "Mendoza", "999111222", "carlos@correo.com");
        Jugador j2 = new Regular(88990011, "Lucia", "Ramos", "999333444", "lucia@correo.com");

        Jugador[] jugadores = new Jugador[2];
        jugadores[0] = j2;
        jugadores[1] = j1;

        Reserva r1 = new Reserva(
                j1, cancha1, "30/11/2026", 18, 2,
                new Jugador[0], new DetalleServicio[0], null
        );
        r1.setNumero(1);

        Reserva r2 = new Reserva(
                j2, cancha1, "30/11/2026", 16, 1,
                new Jugador[0], new DetalleServicio[0], null
        );
        r2.setNumero(2);

        Reserva[] reservas = new Reserva[2];
        reservas[0] = r1;
        reservas[1] = r2;

        GestorReportes gestor = new GestorReportes();

        // 1. Ocupacion por cancha (ejemplo: 1 dia, 14 horas disponibles)
        String[][] ocupacion = gestor.reporteOcupacionCanchas(canchas, reservas, 1, 14);
        System.out.println("=== 1. REPORTE DE OCUPACION ===");
        for (int i = 0; i < ocupacion.length; i++) {
            System.out.println(
                    "Cancha: " + ocupacion[i][0]
                    + " | Horas: " + ocupacion[i][1]
                    + " | Ocupacion: " + ocupacion[i][2]
            );
        }

        // 2. Productividad del personal
        String[] nombres = new String[2];
        nombres[0] = "Ana Torres";
        nombres[1] = "Luis Perez";

        String[] roles = new String[2];
        roles[0] = "Recepcionista";
        roles[1] = "Encargado de cancha";

        int[] cantidades = new int[2];
        cantidades[0] = 5;
        cantidades[1] = 4;

        String[][] productividad = gestor.reporteProductividadPersonal(nombres, roles, cantidades);
        System.out.println("\n=== 2. PRODUCTIVIDAD DEL PERSONAL ===");
        for (int i = 0; i < productividad.length; i++) {
            System.out.println(
                    "Personal: " + productividad[i][0]
                    + " | Rol: " + productividad[i][1]
                    + " | Cantidad: " + productividad[i][2]
            );
        }

        // 3. Jugadores ordenados por reservas finalizadas
        Jugador[] ordenados = gestor.jugadoresPorReservasFinalizadas(jugadores);
        System.out.println("\n=== 3. JUGADORES POR RESERVAS FINALIZADAS ===");
        for (int i = 0; i < ordenados.length; i++) {
            System.out.println(
                    (i + 1) + ". " + ordenados[i].getNombres() + " " + ordenados[i].getApellidos()
                    + " -> Finalizadas: " + ordenados[i].getReservasFinalizadas()
            );
        }

        // 4. Ingresos
        double[] ingresos = gestor.calcularIngresos(reservas);
        System.out.println("\n=== 4. REPORTE DE INGRESOS ===");
        System.out.println("Alquiler canchas: S/ " + ingresos[0]);
        System.out.println("Servicios/Paquetes: S/ " + ingresos[1]);
        System.out.println("Total: S/ " + ingresos[2]);
    }
}
