package cafeteria.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Entidad que representa un pedido de la cafeteria con su descuento ya calculado.
 * Es inmutable: sus datos no cambian despues de crearse.
 */
public class Pedido {

    public static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String cliente;
    private final String tipoCliente;
    private final double subtotal;
    private final double descuento;
    private final LocalDateTime fecha;

    public Pedido(String cliente, String tipoCliente, double subtotal,
                  double descuento, LocalDateTime fecha) {
        this.cliente = cliente;
        this.tipoCliente = tipoCliente;
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.fecha = fecha;
    }

    public String getCliente() {
        return cliente;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getTotal() {
        return subtotal - descuento;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getFechaTexto() {
        return fecha.format(FORMATO_FECHA);
    }
}
