package rf08_Reportes;
//diego
import rf02_canchas.Cancha;
import rf03_jugadores.Jugador;
import rf05_Reservas.DetalleServicio;
import rf05_Reservas.Reserva;

public class GestorReportes {

    // 1. Horas reservadas y porcentaje de ocupacion por cancha
    public String[][] reporteOcupacionCanchas(Cancha[] canchas, Reserva[] reservas,
                                              int diasRango, int horasPorDia) {
        if (canchas == null) {
            String[][] vacio = new String[0][0];
            return vacio;
        }

        String[][] filas = new String[canchas.length][3];
        int totalHorasPeriodo = diasRango * horasPorDia;

        for (int i = 0; i < canchas.length; i++) {
            Cancha canchaActual = canchas[i];
            int horasReservadas = 0;

            if (canchaActual != null) {
                if (reservas != null) {
                    for (int j = 0; j < reservas.length; j++) {
                        Reserva r = reservas[j];
                        if (r != null) {
                            if (r.getCancha() != null) {
                                if (r.getCancha().getCodigo() == canchaActual.getCodigo()) {
                                    horasReservadas = horasReservadas + r.getDuracion();
                                }
                            }
                        }
                    }
                }

                double porcentaje = 0;
                if (totalHorasPeriodo > 0) {
                    porcentaje = (horasReservadas * 100.0) / totalHorasPeriodo;
                }

                filas[i][0] = canchaActual.getNombre();
                filas[i][1] = horasReservadas + "";
                filas[i][2] = porcentaje + "%";
            }
        }

        return filas;
    }

    // 2. Productividad del personal: [nombre, rol, cantidad]
    public String[][] reporteProductividadPersonal(String[] nombres, String[] roles, int[] cantidades) {
        if (nombres == null) {
            String[][] vacio = new String[0][0];
            return vacio;
        }

        String[][] filas = new String[nombres.length][3];
        for (int i = 0; i < nombres.length; i++) {
            filas[i][0] = nombres[i];
            filas[i][1] = roles[i];
            filas[i][2] = cantidades[i] + "";
        }

        return filas;
    }

    // 3. Jugadores ordenados de mayor a menor segun reservas finalizadas
    public Jugador[] jugadoresPorReservasFinalizadas(Jugador[] jugadores) {
        if (jugadores == null) {
            Jugador[] vacio = new Jugador[0];
            return vacio;
        }

        Jugador[] copia = new Jugador[jugadores.length];
        for (int i = 0; i < jugadores.length; i++) {
            copia[i] = jugadores[i];
        }

        for (int i = 0; i < copia.length - 1; i++) {
            for (int j = 0; j < copia.length - 1 - i; j++) {
                Jugador a = copia[j];
                Jugador b = copia[j + 1];

                int cantA = 0;
                int cantB = 0;

                if (a != null) {
                    cantA = a.getReservasFinalizadas();
                }
                if (b != null) {
                    cantB = b.getReservasFinalizadas();
                }

                if (cantA < cantB) {
                    Jugador temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }

        return copia;
    }

    // 4. Ingresos: [0] alquiler canchas | [1] servicios/paquetes | [2] total
    public double[] calcularIngresos(Reserva[] reservas) {
        double ingresoAlquiler = 0;
        double ingresoServicios = 0;

        if (reservas != null) {
            for (int i = 0; i < reservas.length; i++) {
                Reserva r = reservas[i];
                if (r != null) {
                    ingresoAlquiler = ingresoAlquiler + r.calcularAlquiler();

                    DetalleServicio[] detalles = r.getDetalles();
                    if (detalles != null) {
                        for (int j = 0; j < detalles.length; j++) {
                            DetalleServicio d = detalles[j];
                            if (d != null) {
                                if (d.getItem() != null) {
                                    ingresoServicios = ingresoServicios + d.getSubtotal();
                                }
                            }
                        }
                    }
                }
            }
        }

        double total = ingresoAlquiler + ingresoServicios;

        double[] resultado = new double[3];
        resultado[0] = ingresoAlquiler;
        resultado[1] = ingresoServicios;
        resultado[2] = total;

        return resultado;
    }
}
