/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RF11_GUI;

import RF04_ServiciosYPaquetes.GestorServicios;
import rf01_personal.Administrador;
import rf01_personal.EncargadoCancha;
import rf01_personal.GestorEmpleados;
import rf01_personal.Recepcionista;
import rf02_canchas.CanchaFutbol11;
import rf02_canchas.CanchaFutbol5;
import rf02_canchas.CanchaFutbol7;
import rf02_canchas.GestorCanchas;
import rf03_jugadores.GestorJugadores;
import rf05_Reservas.GestorReservas;
import rf07_Facturacion.GestorFacturacion;

/**
 * Clase que arranca el programa: crea los gestores UNA sola vez, carga algunos datos
 * de ejemplo (para poder iniciar sesion y probar) y abre la ventana principal.
 * Ejecutar con clic derecho -> Run File.
 */
public class Principal
{
    public static void main(String[] args)
    {
        GestorEmpleados gestorEmpleados = new GestorEmpleados(20);
        GestorCanchas gestorCanchas = new GestorCanchas(20);
        GestorJugadores gestorJugadores = new GestorJugadores(50);
        GestorServicios gestorServicios = new GestorServicios();
        GestorReservas gestorReservas = new GestorReservas(100);
        GestorFacturacion gestorFacturacion = new GestorFacturacion();

        // Usuarios de ejemplo (usuario / contraseña)
        gestorEmpleados.Registrar(new Administrador("10203040", "Carlos", "Mendoza", "admin", "1234"));
        gestorEmpleados.Registrar(new Recepcionista("20304050", "Ana", "Torres", "recep1", "abcd"));
        gestorEmpleados.Registrar(new EncargadoCancha("30405060", "Luis", "Perez", "cancha1", "9999"));

        // Canchas de ejemplo
        gestorCanchas.Registrar(new CanchaFutbol5(1, "F5-01", 10, 40));
        gestorCanchas.Registrar(new CanchaFutbol7(2, "F7-02", 14, 60));
        gestorCanchas.Registrar(new CanchaFutbol11(3, "F11-03", 22, 100));

        VentanaPrincipal ventana = new VentanaPrincipal(gestorEmpleados, gestorCanchas, gestorJugadores,
                gestorServicios, gestorReservas, gestorFacturacion);
        ventana.setVisible(true);

        // Jugador Regular que ya tiene 4 reservas finalizadas (le falta 1 para pasar a Frecuente)
        // La parte que faltaba para registrar la reserva
        Jugador carlos = new Regular(11111111, "Carlos", "Mena", "987654321", "carlos@mail.com");
        for (int i = 0; i < 4; i++) 
        {
            carlos.incrementarReservasFinalizadas();
        }
        gestorJugadores.Registrar(carlos);
        
        // Jugador Regular nuevo y jugador que ya es Frecuente
        gestorJugadores.Registrar(new Regular(22222222, "Diana", "Ruiz", "987111222", "diana@mail.com"));
        gestorJugadores.Registrar(new Frecuente(33333333, "Lucia", "Vega", "987555666", "lucia@mail.com"));

    }
}
