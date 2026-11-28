package cafeteria.repositorio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Configuracion y prueba de la conexion JDBC.
 * Se ejecuta al iniciar la aplicacion para decidir si se usa la base de datos
 * o el archivo CSV de respaldo.
 */
public class ConexionBD {

    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/cafeteria?serverTimezone=UTC";
    public static final String USUARIO = "root";
    public static final String CLAVE = "";

    private String ultimoMensaje = "";

    /** Abre una nueva conexion. Quien la llama debe cerrarla (try-with-resources). */
    public Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    /**
     * Intenta cargar el driver y conectarse a la base de datos.
     * Maneja por separado ClassNotFoundException y SQLException con mensajes informativos.
     *
     * @return true si la conexion fue exitosa
     */
    public boolean probarConexion() {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            ultimoMensaje = "Driver JDBC no encontrado (" + DRIVER + "). "
                    + "Agregue mysql-connector-j.jar al classpath. Se usara el archivo CSV.";
            System.err.println("[JDBC] " + ultimoMensaje);
            return false;
        }

        // try-with-resources: Connection y Statement se cierran automaticamente
        try (Connection con = abrir();
             Statement st = con.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS pedidos ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "fecha DATETIME NOT NULL, "
                    + "cliente VARCHAR(100) NOT NULL, "
                    + "tipo_cliente VARCHAR(30) NOT NULL, "
                    + "subtotal DECIMAL(10,2) NOT NULL, "
                    + "descuento DECIMAL(10,2) NOT NULL, "
                    + "total DECIMAL(10,2) NOT NULL)");
            ultimoMensaje = "Conexion JDBC exitosa a " + URL;
            System.out.println("[JDBC] " + ultimoMensaje);
            return true;
        } catch (SQLException e) {
            ultimoMensaje = "No se pudo conectar a la base de datos (SQLState " + e.getSQLState()
                    + ", codigo " + e.getErrorCode() + "): " + e.getMessage()
                    + ". Se usara el archivo CSV.";
            System.err.println("[JDBC] " + ultimoMensaje);
            return false;
        }
    }

    public String getUltimoMensaje() {
        return ultimoMensaje;
    }
}
