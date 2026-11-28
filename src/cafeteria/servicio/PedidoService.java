package cafeteria.servicio;

import cafeteria.descuento.CalculadoraDescuento;
import cafeteria.descuento.PoliticasDescuento;
import cafeteria.modelo.Cliente;
import cafeteria.modelo.Pedido;
import cafeteria.repositorio.PedidoRepository;
import cafeteria.repositorio.PersistenciaException;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Logica de negocio: calcula descuentos y registra pedidos.
 * No conoce la GUI ni el tipo concreto de almacenamiento (alta cohesion, bajo acoplamiento).
 */
public class PedidoService {

    /** Tope de descuento total permitido (30 % del subtotal). */
    public static final double DESCUENTO_MAXIMO = 0.30;

    private final PedidoRepository repositorio;

    public PedidoService(PedidoRepository repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Construye la regla final: descuento por tipo de cliente + promocion por volumen,
     * limitada al tope maximo. Todo se compone con lambdas sobre la interfaz funcional.
     */
    public CalculadoraDescuento reglaPara(Cliente cliente) {
        CalculadoraDescuento combinada = cliente.getReglaDescuento()
                .combinarCon(PoliticasDescuento.promocionPorVolumen());
        return monto -> Math.min(combinada.calcular(monto), monto * DESCUENTO_MAXIMO);
    }

    /** Calcula el descuento, crea el pedido y lo guarda en el repositorio. */
    public Pedido registrarPedido(Cliente cliente, double monto) throws PersistenciaException {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }
        double descuento = redondear(reglaPara(cliente).calcular(monto));
        Pedido pedido = new Pedido(cliente.getNombre(), cliente.getTipo(), redondear(monto),
                descuento, LocalDateTime.now());
        repositorio.guardar(pedido);
        return pedido;
    }

    public List<Pedido> historial() throws PersistenciaException {
        return repositorio.listarTodos();
    }

    /** Total vendido usando Streams (programacion funcional). */
    public double totalVendido(List<Pedido> pedidos) {
        return pedidos.stream().mapToDouble(Pedido::getTotal).sum();
    }

    /** Total descontado usando Streams. */
    public double totalDescontado(List<Pedido> pedidos) {
        return pedidos.stream().mapToDouble(Pedido::getDescuento).sum();
    }

    public String descripcionAlmacenamiento() {
        return repositorio.descripcion();
    }

    private static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
