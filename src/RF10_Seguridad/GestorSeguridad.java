package RF10_Seguridad;

/**
 *
 * @author diego
 */
import rf01_personal.Empleado;

public class GestorSeguridad {

    // Valida usuario y contrasena contra un arreglo de empleados
    public Empleado autenticar(Empleado[] empleados, String usuarioIngresado, String contrasenaIngresada) {
        if (empleados == null) {
            return null;
        }
        if (usuarioIngresado == null) {
            return null;
        }
        if (usuarioIngresado.length() == 0) {
            return null;
        }
        if (contrasenaIngresada == null) {
            return null;
        }
        if (contrasenaIngresada.length() == 0) {
            return null;
        }

        for (int i = 0; i < empleados.length; i++) {
            Empleado emp = empleados[i];
            if (emp != null) {
                if (emp.getUsuario().equals(usuarioIngresado)) {
                    if (emp.getContraseña().equals(contrasenaIngresada)) {
                        Empleado empleadoEncontrado = emp;
                        return empleadoEncontrado;
                    }
                }
            }
        }

        return null;
    }

    // Verifica permisos usando los metodos de Empleado
    // Opciones: "TARIFAS_CANCHAS", "JUGADORES_RESERVAS", "PARTIDOS_INCIDENCIAS", "REPORTES"
    public boolean tienePermiso(Empleado empleado, String opcion) {
        if (empleado == null) {
            return false;
        }
        if (opcion == null) {
            return false;
        }

        if (opcion == "TARIFAS_CANCHAS") {
            return empleado.puedeGestionarCanchas();
        }
        if (opcion == "JUGADORES_RESERVAS") {
            if (empleado.puedeGestionarJugadores()) {
                return true;
            }
            return empleado.puedeGestionarReservas();
        }
        if (opcion == "PARTIDOS_INCIDENCIAS") {
            return empleado.puedeOperarPartidos();
        }
        if (opcion == "REPORTES") {
            return empleado.puedeVerReportes();
        }

        return false;
    }
}
