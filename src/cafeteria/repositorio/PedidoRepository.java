package cafeteria.repositorio;

import cafeteria.modelo.Pedido;

import java.util.List;

/**
 * Abstraccion de la persistencia de pedidos (patron Repositorio).
 * El servicio depende de esta interfaz y no de una implementacion concreta
 * (principio de Inversion de Dependencias - SOLID), por eso se puede usar
 * una base de datos (JDBC) o un archivo CSV sin cambiar la logica de negocio.
 */
public interface PedidoRepository {

    void guardar(Pedido pedido) throws PersistenciaException;

    List<Pedido> listarTodos() throws PersistenciaException;

    /** Descripcion del medio de almacenamiento, para mostrar en la GUI. */
    String descripcion();
}
