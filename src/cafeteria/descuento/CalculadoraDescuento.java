package cafeteria.descuento;

/**
 * Interfaz funcional que representa una regla de descuento.
 * Recibe el monto del pedido y devuelve el valor (en dinero) que se descuenta.
 * Al tener un unico metodo abstracto puede implementarse con expresiones lambda.
 */
@FunctionalInterface
public interface CalculadoraDescuento {

    /**
     * @param monto subtotal del pedido
     * @return valor del descuento a restar del subtotal
     */
    double calcular(double monto);

    /**
     * Combina esta regla con otra: el descuento resultante es la suma de ambos,
     * nunca mayor que el monto original. Metodo default = composicion funcional.
     */
    default CalculadoraDescuento combinarCon(CalculadoraDescuento otra) {
        return monto -> Math.min(monto, this.calcular(monto) + otra.calcular(monto));
    }

    /** Regla neutra: no aplica descuento. */
    static CalculadoraDescuento sinDescuento() {
        return monto -> 0.0;
    }
}
