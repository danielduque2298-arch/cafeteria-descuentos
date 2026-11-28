package cafeteria.repositorio;

import cafeteria.modelo.Pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/** Persistencia de pedidos en MySQL mediante JDBC. */
public class JdbcPedidoRepository implements PedidoRepository {

    private final ConexionBD conexionBD;

    public JdbcPedidoRepository(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    @Override
    public void guardar(Pedido p) throws PersistenciaException {
        String sql = "INSERT INTO pedidos (fecha, cliente, tipo_cliente, subtotal, descuento, total) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = conexionBD.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(p.getFecha()));
            ps.setString(2, p.getCliente());
            ps.setString(3, p.getTipoCliente());
            ps.setDouble(4, p.getSubtotal());
            ps.setDouble(5, p.getDescuento());
            ps.setDouble(6, p.getTotal());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error SQL al guardar el pedido: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Pedido> listarTodos() throws PersistenciaException {
        String sql = "SELECT fecha, cliente, tipo_cliente, subtotal, descuento FROM pedidos ORDER BY id";
        List<Pedido> pedidos = new ArrayList<>();
        try (Connection con = conexionBD.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                pedidos.add(new Pedido(rs.getString("cliente"), rs.getString("tipo_cliente"),
                        rs.getDouble("subtotal"), rs.getDouble("descuento"),
                        rs.getTimestamp("fecha").toLocalDateTime()));
            }
            return pedidos;
        } catch (SQLException e) {
            throw new PersistenciaException("Error SQL al listar pedidos: " + e.getMessage(), e);
        }
    }

    @Override
    public String descripcion() {
        return "Base de datos MySQL (" + ConexionBD.URL + ")";
    }
}
