package cafeteria;

import cafeteria.repositorio.ConexionBD;
import cafeteria.repositorio.CsvPedidoRepository;
import cafeteria.repositorio.JdbcPedidoRepository;
import cafeteria.repositorio.PedidoRepository;
import cafeteria.servicio.PedidoService;
import cafeteria.ui.VentanaCafeteria;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Punto de entrada. Intenta la conexion JDBC al inicio; si falla,
 * usa el repositorio CSV. Luego arma las dependencias y abre la GUI.
 */
public class App {

    public static final String ARCHIVO_CSV = "pedidos.csv";

    public static void main(String[] args) {
        ConexionBD conexion = new ConexionBD();
        boolean hayBD = conexion.probarConexion();

        PedidoRepository repositorio = hayBD
                ? new JdbcPedidoRepository(conexion)
                : new CsvPedidoRepository(ARCHIVO_CSV);
        PedidoService servicio = new PedidoService(repositorio);

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("No se pudo aplicar el look and feel del sistema: " + e.getMessage());
            }
            new VentanaCafeteria(servicio, conexion.getUltimoMensaje()).setVisible(true);
        });
    }
}
