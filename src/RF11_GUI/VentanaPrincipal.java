package RF11_GUI;

import RF04_ServiciosYPaquetes.GestorServicios;
import RF10_Seguridad.GestorSeguridad;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import rf01_personal.Empleado;
import rf01_personal.GestorEmpleados;
import rf02_canchas.Cancha;
import rf02_canchas.GestorCanchas;
import rf03_jugadores.GestorJugadores;
import rf03_jugadores.Jugador;
import rf05_Reservas.DetalleServicio;
import rf05_Reservas.GestorReservas;
import rf05_Reservas.Reserva;
import rf07_Facturacion.Boleta;
import rf07_Facturacion.Factura;
import rf07_Facturacion.GestorFacturacion;

public class VentanaPrincipal extends JFrame {

    private GestorEmpleados gestorEmpleados;
    private GestorCanchas gestorCanchas;
    private GestorJugadores gestorJugadores;
    private GestorServicios gestorServicios;
    private GestorReservas gestorReservas;
    private GestorFacturacion gestorFacturacion;
    private GestorSeguridad seguridad;
    private Empleado usuarioActual;

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin, btnCerrarSesion;
    private JLabel lblEstadoSesion;
    private JButton btnCanchasTarifas, btnJugadoresReservas, btnPartidosIncidencias, btnFacturacion, btnReportes;
    private JComboBox<String> comboCanchas;
    private JTextField txtFecha;
    private JButton btnVerAgenda;
    private JTextArea areaAgenda;

    public VentanaPrincipal(GestorEmpleados gestorEmpleados,
                            GestorCanchas gestorCanchas,
                            GestorJugadores gestorJugadores,
                            GestorServicios gestorServicios,
                            GestorReservas gestorReservas,
                            GestorFacturacion gestorFacturacion) {
        this.gestorEmpleados = gestorEmpleados;
        this.gestorCanchas = gestorCanchas;
        this.gestorJugadores = gestorJugadores;
        this.gestorServicios = gestorServicios;
        this.gestorReservas = gestorReservas;
        this.gestorFacturacion = gestorFacturacion;
        this.seguridad = new GestorSeguridad();

        setTitle("Complejo Deportivo - RF11");
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicializarComponentes();
        cargarCanchasCombo();
        actualizarPermisos();
        setSize(860, 560);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(20, 15, 60, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(80, 15, 105, 25);
        add(txtUsuario);

        JLabel lblClave = new JLabel("Clave:");
        lblClave.setBounds(195, 15, 45, 25);
        add(lblClave);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(240, 15, 105, 25);
        add(txtContrasena);

        btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(355, 15, 90, 25);
        add(btnLogin);

        btnCerrarSesion = new JButton("Salir");
        btnCerrarSesion.setBounds(455, 15, 70, 25);
        add(btnCerrarSesion);

        lblEstadoSesion = new JLabel("Sin sesion");
        lblEstadoSesion.setBounds(535, 15, 290, 25);
        add(lblEstadoSesion);

        btnCanchasTarifas = new JButton("Canchas y Tarifas");
        btnCanchasTarifas.setBounds(20, 65, 195, 35);
        add(btnCanchasTarifas);

        btnJugadoresReservas = new JButton("Jugadores y Reservas");
        btnJugadoresReservas.setBounds(20, 110, 195, 35);
        add(btnJugadoresReservas);

        btnPartidosIncidencias = new JButton("Partidos / Estados");
        btnPartidosIncidencias.setBounds(20, 155, 195, 35);
        add(btnPartidosIncidencias);

        btnFacturacion = new JButton("Facturacion");
        btnFacturacion.setBounds(20, 200, 195, 35);
        add(btnFacturacion);

        btnReportes = new JButton("Reportes (RF08)");
        btnReportes.setBounds(20, 245, 195, 35);
        add(btnReportes);

        JLabel lblCancha = new JLabel("Cancha:");
        lblCancha.setBounds(230, 65, 55, 25);
        add(lblCancha);

        comboCanchas = new JComboBox<String>();
        comboCanchas.setBounds(285, 65, 180, 25);
        add(comboCanchas);

        JLabel lblFecha = new JLabel("Fecha:");
        lblFecha.setBounds(475, 65, 45, 25);
        add(lblFecha);

        txtFecha = new JTextField("30/11/2026");
        txtFecha.setBounds(520, 65, 95, 25);
        add(txtFecha);

        btnVerAgenda = new JButton("Ver Agenda");
        btnVerAgenda.setBounds(625, 65, 190, 25);
        add(btnVerAgenda);

        areaAgenda = new JTextArea();
        areaAgenda.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaAgenda);
        scroll.setBounds(230, 105, 585, 385);
        add(scroll);

        JLabel borde = new JLabel("");
        borde.setBounds(830, 505, 10, 10);
        add(borde);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarSesion();
            }
        });
        btnCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });
        btnCanchasTarifas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarCanchas();
            }
        });
        btnJugadoresReservas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gestionarReservas();
            }
        });
        btnPartidosIncidencias.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarEstadoReserva();
            }
        });
        btnFacturacion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                emitirComprobante();
            }
        });
        btnReportes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarReportes();
            }
        });
        btnVerAgenda.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarAgenda();
            }
        });
    }

    public void cargarCanchasCombo() {
        comboCanchas.removeAllItems();
        if (gestorCanchas == null) {
            return;
        }
        Cancha[] lista = gestorCanchas.getCanchas();
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null) {
                comboCanchas.addItem(lista[i].getCodigo() + " - " + lista[i].getNombre());
            }
        }
    }

    private void iniciarSesion() {
        String u = txtUsuario.getText();
        String p = new String(txtContrasena.getPassword());
        if (u.length() == 0) {
            JOptionPane.showMessageDialog(this, "Ingrese usuario.");
            return;
        }
        if (p.length() == 0) {
            JOptionPane.showMessageDialog(this, "Ingrese clave.");
            return;
        }
        Empleado[] le = new Empleado[0];
        if (gestorEmpleados != null) {
            le = gestorEmpleados.getEmpleados();
        }
        Empleado emp = seguridad.autenticar(le, u, p);
        if (emp == null) {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas.");
            return;
        }
        usuarioActual = emp;
        lblEstadoSesion.setText(emp.getNombreCompleto() + " (" + emp.getRol() + ")");
        actualizarPermisos();
    }

    private void cerrarSesion() {
        usuarioActual = null;
        txtUsuario.setText("");
        txtContrasena.setText("");
        lblEstadoSesion.setText("Sin sesion");
        areaAgenda.setText("");
        actualizarPermisos();
    }

    private void actualizarPermisos() {
        boolean log = (usuarioActual != null);
        btnCanchasTarifas.setEnabled(log && usuarioActual.puedeGestionarCanchas());
        btnJugadoresReservas.setEnabled(log && (usuarioActual.puedeGestionarJugadores() || usuarioActual.puedeGestionarReservas()));
        btnPartidosIncidencias.setEnabled(log && (usuarioActual.puedeOperarPartidos() || usuarioActual.puedeGestionarReservas()));
        btnFacturacion.setEnabled(log && usuarioActual.puedeFacturar());
        btnReportes.setEnabled(log && usuarioActual.puedeVerReportes());
        btnVerAgenda.setEnabled(log && usuarioActual.puedeVerAgenda());
    }

    private void mostrarCanchas() {
        if (gestorCanchas == null) {
            return;
        }
        String t = "CANCHAS:\n\n";
        Cancha[] lista = gestorCanchas.getCanchas();
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null) {
                t = t + lista[i].getCodigo() + " - " + lista[i].getNombre()
                        + " | " + lista[i].getEstadoTexto()
                        + " | Base: S/ " + lista[i].getTarifaBase() + "\n";
            }
        }
        areaAgenda.setText(t);
    }

    private void gestionarReservas() {
        String[] ops = {"Ver Reservas", "Nueva Reserva"};
        int sel = JOptionPane.showOptionDialog(this, "Elija accion:", "Reservas",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, ops, ops[0]);
        if (sel == 0 && gestorReservas != null) {
            String t = "RESERVAS:\n\n";
            Reserva[] lr = gestorReservas.getReservas();
            for (int i = 0; i < lr.length; i++) {
                if (lr[i] != null) {
                    t = t + "#" + lr[i].getNumero() + " | " + lr[i].getFecha()
                            + " " + lr[i].getHoraInicio() + "-" + lr[i].getHoraFin() + "h"
                            + " | " + lr[i].getCancha().getNombre()
                            + " | " + lr[i].getEstadoTexto() + "\n";
                }
            }
            areaAgenda.setText(t);
        } else if (sel == 1 && gestorJugadores != null && gestorCanchas != null && gestorReservas != null) {
            String dniStr = JOptionPane.showInputDialog(this, "DNI jugador:");
            if (dniStr == null || dniStr.length() == 0) {
                return;
            }
            Jugador j = gestorJugadores.buscarPorDni(Integer.parseInt(dniStr));
            String codStr = JOptionPane.showInputDialog(this, "Codigo cancha:");
            if (codStr == null || codStr.length() == 0) {
                return;
            }
            Cancha c = gestorCanchas.buscarPorCodigo(Integer.parseInt(codStr));
            String fecha = JOptionPane.showInputDialog(this, "Fecha:", txtFecha.getText());
            String hIniStr = JOptionPane.showInputDialog(this, "Hora inicio:", "18");
            String durStr = JOptionPane.showInputDialog(this, "Duracion (h):", "1");
            String partStr = JOptionPane.showInputDialog(this, "Participantes:", "10");
            if (j == null || c == null || fecha == null || hIniStr == null || durStr == null || partStr == null) {
                JOptionPane.showMessageDialog(this, "Datos invalidos.");
                return;
            }
            Jugador[] parts = new Jugador[Integer.parseInt(partStr)];
            for (int i = 0; i < parts.length; i++) {
                parts[i] = j;
            }
            Reserva r = new Reserva(j, c, fecha, Integer.parseInt(hIniStr), Integer.parseInt(durStr),
                    parts, new DetalleServicio[0], usuarioActual);
            r.registrarEstadoInicial();
            String err = gestorReservas.CrearReserva(r);
            JOptionPane.showMessageDialog(this, err != null ? err : "Reserva #" + r.getNumero() + " creada.");
        }
    }

    private void cambiarEstadoReserva() {
        if (gestorReservas == null) {
            return;
        }
        String numStr = JOptionPane.showInputDialog(this, "Numero de reserva:");
        if (numStr == null || numStr.length() == 0) {
            return;
        }
        Reserva r = gestorReservas.buscarPorNumero(Integer.parseInt(numStr));
        if (r == null) {
            JOptionPane.showMessageDialog(this, "Reserva no encontrada.");
            return;
        }
        String[] ops = {"Confirmar", "Iniciar", "Finalizar", "Historial"};
        int sel = JOptionPane.showOptionDialog(this, "Reserva #" + r.getNumero() + " (" + r.getEstadoTexto() + ")",
                "Estado", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, ops, ops[0]);
        if (sel == 0) {
            areaAgenda.setText(r.confirmar(usuarioActual, txtFecha.getText()));
        } else if (sel == 1) {
            areaAgenda.setText(r.iniciar(usuarioActual, txtFecha.getText()));
            cargarCanchasCombo();
        } else if (sel == 2) {
            int ant = r.getEstado();
            String m = r.finalizar(usuarioActual, txtFecha.getText());
            if (ant != Reserva.FINALIZADA && r.getEstado() == Reserva.FINALIZADA && gestorJugadores != null) {
                gestorJugadores.sumarReservaFinalizada(r.getTitular().getDNI());
            }
            cargarCanchasCombo();
            areaAgenda.setText(m);
        } else if (sel == 3) {
            areaAgenda.setText(r.verHistorial());
        }
    }

    private void emitirComprobante() {
        if (gestorFacturacion == null || gestorReservas == null) {
            return;
        }
        String numStr = JOptionPane.showInputDialog(this, "Numero de reserva:");
        if (numStr == null || numStr.length() == 0) {
            return;
        }
        Reserva r = gestorReservas.buscarPorNumero(Integer.parseInt(numStr));
        if (r == null) {
            JOptionPane.showMessageDialog(this, "Reserva no encontrada.");
            return;
        }
        String[] tipos = {"Boleta", "Factura"};
        int sel = JOptionPane.showOptionDialog(this, "Tipo de comprobante:", "Facturacion",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);
        String incStr = JOptionPane.showInputDialog(this, "Incidencias S/:", "0");
        if (sel < 0 || incStr == null) {
            return;
        }
        double inc = Double.parseDouble(incStr);
        double ad = (r.getEstado() == Reserva.PENDIENTE) ? 0 : r.calcularAlquiler() * 0.50;
        if (sel == 0) {
            Boleta b = gestorFacturacion.emitirBoleta(r, txtFecha.getText(), inc, ad,
                    r.getTitular().getNombres() + " " + r.getTitular().getApellidos(), "" + r.getTitular().getDNI());
            areaAgenda.setText(b.VerInfo());
        } else {
            String ruc = JOptionPane.showInputDialog(this, "RUC:");
            String rz = JOptionPane.showInputDialog(this, "Razon Social:");
            Factura f = gestorFacturacion.emitirFactura(r, txtFecha.getText(), inc, ad, ruc, rz);
            if (f == null) {
                JOptionPane.showMessageDialog(this, "Exige RUC y Razon Social.");
            } else {
                areaAgenda.setText(f.VerInfo());
            }
        }
    }

    private void mostrarReportes() {
        String rep = "=== REPORTES RF08 ===\n\n1. OCUPACION:\n";
        if (gestorCanchas != null && gestorReservas != null) {
            for (Cancha c : gestorCanchas.getCanchas()) {
                if (c != null) {
                    int h = 0;
                    for (Reserva r : gestorReservas.getReservas()) {
                        if (r != null && r.getEstado() != Reserva.CANCELADA && r.getCancha().getCodigo() == c.getCodigo()) {
                            h = h + r.getDuracion();
                        }
                    }
                    rep = rep + c.getNombre() + ": " + h + "h (" + ((h * 100.0) / 15.0) + "%)\n";
                }
            }
        }
        rep = rep + "\n2. PRODUCTIVIDAD:\n";
        if (gestorEmpleados != null && gestorReservas != null) {
            for (Empleado e : gestorEmpleados.getEmpleados()) {
                if (e != null) {
                    int cnt = 0;
                    for (Reserva r : gestorReservas.getReservas()) {
                        if (r != null && r.getRegistradoPor() != null && r.getRegistradoPor().getDNI().equals(e.getDNI())) {
                            cnt++;
                        }
                    }
                    rep = rep + e.getNombreCompleto() + " (" + e.getRol() + "): " + cnt + "\n";
                }
            }
        }
        rep = rep + "\n3. JUGADORES FINALIZADAS:\n";
        if (gestorJugadores != null) {
            for (Jugador j : gestorJugadores.getJugadores()) {
                if (j != null) {
                    rep = rep + j.getNombres() + " " + j.getApellidos() + ": " + j.getReservasFinalizadas() + "\n";
                }
            }
        }
        rep = rep + "\n4. INGRESOS:\n";
        double alq = 0, serv = 0;
        if (gestorReservas != null) {
            for (Reserva r : gestorReservas.getReservas()) {
                if (r != null && r.getEstado() != Reserva.CANCELADA) {
                    double a = r.calcularAlquiler();
                    if (r.getTitular().esFrecuente()) {
                        a = a - r.getTitular().calcularDescuento(a);
                    }
                    alq = alq + a;
                    for (DetalleServicio d : r.getDetalles()) {
                        serv = serv + d.getSubtotal();
                    }
                }
            }
        }
        rep = rep + "Alquiler: S/ " + alq + " | Servicios: S/ " + serv + " | Total: S/ " + (alq + serv) + "\n";
        areaAgenda.setText(rep);
    }

    private void mostrarAgenda() {
        String fecha = txtFecha.getText();
        int idx = comboCanchas.getSelectedIndex();
        if (gestorCanchas == null || idx < 0 || fecha.length() == 0) {
            return;
        }
        Cancha c = gestorCanchas.getCanchas()[idx];
        if (c == null) {
            return;
        }
        String t = "AGENDA - " + c.getNombre() + " (" + fecha + ")\n\n";
        Reserva[] lr = (gestorReservas != null) ? gestorReservas.getReservas() : new Reserva[0];
        for (int h = 8; h < 23; h++) {
            String est = "LIBRE";
            for (Reserva r : lr) {
                if (r != null && r.getEstado() != Reserva.CANCELADA && r.getCancha().getCodigo() == c.getCodigo()
                        && r.getFecha().equals(fecha) && h >= r.getHoraInicio() && h < r.getHoraFin()) {
                    est = "OCUPADO (#" + r.getNumero() + " - " + r.getEstadoTexto() + ")";
                }
            }
            t = t + h + ":00 - " + (h + 1) + ":00 -> " + est + "\n";
        }
        areaAgenda.setText(t);
    }
}
