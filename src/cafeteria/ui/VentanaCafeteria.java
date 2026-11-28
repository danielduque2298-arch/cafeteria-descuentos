package cafeteria.ui;

import cafeteria.modelo.Cliente;
import cafeteria.modelo.ClienteFactory;
import cafeteria.modelo.Pedido;
import cafeteria.repositorio.PersistenciaException;
import cafeteria.servicio.PedidoService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Locale;

/**
 * Interfaz grafica Swing. Solo se encarga de capturar datos y mostrar resultados;
 * toda la logica de descuentos esta en {@link PedidoService}.
 */
public class VentanaCafeteria extends JFrame {

    private static final Color COLOR_PRIMARIO = new Color(111, 78, 55);

    private final PedidoService servicio;

    private final JTextField txtNombre = new JTextField(18);
    private final JComboBox<String> cmbTipo = new JComboBox<>(ClienteFactory.TIPOS);
    private final JTextField txtMonto = new JTextField(10);
    private final JButton btnCalcular = new JButton("Calcular descuento");
    private final JButton btnHistorial = new JButton("Ver historial");
    private final JButton btnLimpiar = new JButton("Limpiar");
    private final JTextArea txtResultado = new JTextArea(14, 46);
    private final JLabel lblEstado = new JLabel();

    public VentanaCafeteria(PedidoService servicio, String mensajeConexion) {
        super("Cafeteria - Gestion de descuentos");
        this.servicio = servicio;
        construirInterfaz();
        registrarEventos();
        lblEstado.setText("Almacenamiento: " + servicio.descripcionAlmacenamiento());
        txtResultado.setText("Estado de la conexion JDBC:\n" + mensajeConexion + "\n\n"
                + "Ingrese el nombre, el tipo de cliente y el monto del pedido.\n");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void construirInterfaz() {
        JLabel titulo = new JLabel("Cafeteria Universitaria - Descuentos", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(COLOR_PRIMARIO);
        encabezado.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        encabezado.add(titulo, BorderLayout.CENTER);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del pedido"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 8, 6, 8);
        g.anchor = GridBagConstraints.WEST;
        agregarFila(formulario, g, 0, "Nombre del cliente:", txtNombre);
        agregarFila(formulario, g, 1, "Tipo de cliente:", cmbTipo);
        agregarFila(formulario, g, 2, "Monto del pedido ($):", txtMonto);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        btnCalcular.setFont(btnCalcular.getFont().deriveFont(Font.BOLD));
        btnCalcular.setFocusPainted(false);
        cmbTipo.setPrototypeDisplayValue("Estudiante   ");
        botones.add(btnCalcular);
        botones.add(btnHistorial);
        botones.add(btnLimpiar);
        g.gridx = 0;
        g.gridy = 3;
        g.gridwidth = 2;
        g.anchor = GridBagConstraints.CENTER;
        formulario.add(botones, g);

        JLabel reglas = new JLabel("<html><b>Reglas:</b> Estudiante 15 % · Docente 10 % · Regular 0 %"
                + " · +5 % adicional si el pedido es de $20 o mas (tope 30 %)</html>");
        reglas.setFont(reglas.getFont().deriveFont(11f));
        g.gridy = 4;
        formulario.add(reglas, g);

        txtResultado.setEditable(false);
        txtResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(txtResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado"));

        lblEstado.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        lblEstado.setFont(lblEstado.getFont().deriveFont(11f));

        JPanel centro = new JPanel(new BorderLayout(8, 8));
        centro.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(scroll, BorderLayout.CENTER);

        getContentPane().setLayout(new BorderLayout());
        add(encabezado, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(lblEstado, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(btnCalcular);
    }

    private void agregarFila(JPanel panel, GridBagConstraints g, int fila, String etiqueta,
                             java.awt.Component campo) {
        g.gridwidth = 1;
        g.gridx = 0;
        g.gridy = fila;
        panel.add(new JLabel(etiqueta), g);
        g.gridx = 1;
        panel.add(campo, g);
    }

    private void registrarEventos() {
        // ActionListener implementado como clase interna con nombre
        btnCalcular.addActionListener(new CalcularListener());
        // ActionListener implementado con expresiones lambda
        btnHistorial.addActionListener(e -> mostrarHistorial());
        btnLimpiar.addActionListener(e -> limpiar());
    }

    /** Listener del boton principal: integra el monto ingresado con la logica lambda. */
    private class CalcularListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            procesarPedido();
        }
    }

    /** Metodo publico para pruebas automaticas y capturas de evidencia. */
    public void procesarPedido() {
        String nombre = txtNombre.getText().trim();
        String textoMonto = txtMonto.getText().trim().replace(',', '.');
        if (nombre.isEmpty()) {
            mostrarError("Ingrese el nombre del cliente.", txtNombre);
            return;
        }
        double monto;
        try {
            monto = Double.parseDouble(textoMonto);
        } catch (NumberFormatException ex) {
            mostrarError("El monto debe ser un numero valido (ej. 12.50).", txtMonto);
            return;
        }
        if (monto <= 0) {
            mostrarError("El monto debe ser mayor que cero.", txtMonto);
            return;
        }

        Cliente cliente = ClienteFactory.crear((String) cmbTipo.getSelectedItem(), nombre);
        try {
            Pedido p = servicio.registrarPedido(cliente, monto);
            double porcentaje = p.getDescuento() / p.getSubtotal() * 100;
            txtResultado.setText(String.format(Locale.US,
                    "PEDIDO REGISTRADO%n"
                            + "------------------------------------------%n"
                            + "Fecha:          %s%n"
                            + "Cliente:        %s%n"
                            + "Tipo:           %s%n"
                            + "Subtotal:       $ %10.2f%n"
                            + "Descuento:      $ %10.2f  (%.1f %%)%n"
                            + "------------------------------------------%n"
                            + "TOTAL A PAGAR:  $ %10.2f%n%n"
                            + "Guardado en: %s%n",
                    p.getFechaTexto(), p.getCliente(), p.getTipoCliente(), p.getSubtotal(),
                    p.getDescuento(), porcentaje, p.getTotal(),
                    servicio.descripcionAlmacenamiento()));
        } catch (PersistenciaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de persistencia",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Metodo publico para pruebas automaticas y capturas de evidencia. */
    public void mostrarHistorial() {
        try {
            List<Pedido> pedidos = servicio.historial();
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("HISTORIAL DE PEDIDOS (%d)%n", pedidos.size()));
            sb.append(String.format("%-19s %-14s %-10s %8s %8s %8s%n",
                    "Fecha", "Cliente", "Tipo", "Subtot.", "Desc.", "Total"));
            pedidos.forEach(p -> sb.append(String.format(Locale.US,
                    "%-19s %-14.14s %-10s %8.2f %8.2f %8.2f%n",
                    p.getFechaTexto(), p.getCliente(), p.getTipoCliente(),
                    p.getSubtotal(), p.getDescuento(), p.getTotal())));
            sb.append(String.format(Locale.US, "%nTotal vendido: $ %.2f   Total descontado: $ %.2f%n",
                    servicio.totalVendido(pedidos), servicio.totalDescontado(pedidos)));
            txtResultado.setText(sb.toString());
            txtResultado.setCaretPosition(0);
        } catch (PersistenciaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de persistencia",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtMonto.setText("");
        cmbTipo.setSelectedIndex(0);
        txtResultado.setText("");
        txtNombre.requestFocus();
    }

    private void mostrarError(String mensaje, JTextField campo) {
        txtResultado.setText("ERROR: " + mensaje);
        JOptionPane.showMessageDialog(this, mensaje, "Dato invalido", JOptionPane.WARNING_MESSAGE);
        campo.requestFocus();
    }

    // Accesores usados solo para generar evidencia automatizada
    public JTextField getTxtNombre() { return txtNombre; }
    public JTextField getTxtMonto() { return txtMonto; }
    public JComboBox<String> getCmbTipo() { return cmbTipo; }
}
