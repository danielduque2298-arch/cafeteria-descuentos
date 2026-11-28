package cafeteria.descuento;

/**
 * Catalogo de reglas de descuento definidas con expresiones lambda.
 * Cada metodo devuelve una implementacion de la interfaz funcional
 * {@link CalculadoraDescuento}.
 */
public final class PoliticasDescuento {

    /** Monto a partir del cual se aplica la promocion por volumen. */
    public static final double MONTO_PROMOCION = 20.0;
    /** Porcentaje adicional de la promocion por volumen. */
    public static final double PORCENTAJE_PROMOCION = 0.05;

    private PoliticasDescuento() {
        // Clase utilitaria: no se instancia
    }

    /** Descuento porcentual fijo, p. ej. porcentaje(0.10) = 10 %. */
    public static CalculadoraDescuento porcentaje(double tasa) {
        return monto -> monto * tasa;
    }

    /** Descuento adicional cuando el pedido supera un monto minimo. */
    public static CalculadoraDescuento promocionPorVolumen() {
        return monto -> monto >= MONTO_PROMOCION ? monto * PORCENTAJE_PROMOCION : 0.0;
    }
}
