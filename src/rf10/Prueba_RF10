package RF10_Seguridad;

import rf01_personal.Administrador;
import rf01_personal.Empleado;
import rf01_personal.EncargadoCancha;
import rf01_personal.Recepcionista;

public class Prueba_RF10 {

    public static void main(String[] args) {
        // Ajusta los constructores segun como los tengas en Administrador, Recepcionista y EncargadoCancha
        Empleado admin = new Administrador("10203040", "Carlos", "Mendoza", "admin", "1234");
        Empleado recep = new Recepcionista("20304050", "Ana", "Torres", "recep1", "abcd");
        Empleado encargado = new EncargadoCancha("30405060", "Luis", "Perez", "cancha1", "9999");

        Empleado[] empleados = new Empleado[3];
        empleados[0] = admin;
        empleados[1] = recep;
        empleados[2] = encargado;

        GestorSeguridad seguridad = new GestorSeguridad();

        // 1. Credenciales incorrectas -> acceso denegado
        Empleado fallo = seguridad.autenticar(empleados, "recep1", "claveMal");
        System.out.println("=== PRUEBA 1: CREDENCIALES INCORRECTAS ===");
        if (fallo == null) {
            System.out.println("Acceso denegado: usuario o contrasena incorrectos.");
        }

        // 2. Ingreso valido como Recepcionista -> solo jugadores y reservas
        Empleado sesionRecep = seguridad.autenticar(empleados, "recep1", "abcd");
        System.out.println("\n=== PRUEBA 2: RECEPCIONISTA ===");
        if (sesionRecep != null) {
            System.out.println("Ingreso valido: " + sesionRecep.getNombreCompleto() + " (" + sesionRecep.getRol() + ")");
            System.out.println("Puede gestionar jugadores y reservas: " + seguridad.tienePermiso(sesionRecep, "JUGADORES_RESERVAS"));
            System.out.println("Puede modificar tarifas y canchas: " + seguridad.tienePermiso(sesionRecep, "TARIFAS_CANCHAS"));
        }

        // 3. Ingreso valido como Encargado de Cancha -> solo inicio, cierre e incidencias
        Empleado sesionEncargado = seguridad.autenticar(empleados, "cancha1", "9999");
        System.out.println("\n=== PRUEBA 3: ENCARGADO DE CANCHA ===");
        if (sesionEncargado != null) {
            System.out.println("Ingreso valido: " + sesionEncargado.getNombreCompleto() + " (" + sesionEncargado.getRol() + ")");
            System.out.println("Puede registrar inicio/cierre/incidencias: " + seguridad.tienePermiso(sesionEncargado, "PARTIDOS_INCIDENCIAS"));
            System.out.println("Puede modificar tarifas y canchas: " + seguridad.tienePermiso(sesionEncargado, "TARIFAS_CANCHAS"));
        }

        // 4. Ingreso valido como Administrador -> tarifas y canchas
        Empleado sesionAdmin = seguridad.autenticar(empleados, "admin", "1234");
        System.out.println("\n=== PRUEBA 4: ADMINISTRADOR ===");
        if (sesionAdmin != null) {
            System.out.println("Ingreso valido: " + sesionAdmin.getNombreCompleto() + " (" + sesionAdmin.getRol() + ")");
            System.out.println("Puede modificar tarifas y canchas: " + seguridad.tienePermiso(sesionAdmin, "TARIFAS_CANCHAS"));
        }
    }
}
