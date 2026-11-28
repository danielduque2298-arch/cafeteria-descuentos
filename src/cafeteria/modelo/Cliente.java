package cafeteria.modelo;

import cafeteria.descuento.CalculadoraDescuento;

/**
 * Clase abstracta base de la jerarquia de clientes (herencia).
 * Cada subclase define su propia regla de descuento (polimorfismo),
 * por lo que agregar un nuevo tipo de cliente no obliga a modificar
 * el codigo existente (principio Abierto/Cerrado - SOLID).
 */
public abstract class Cliente {

    private final String nombre;

    protected Cliente(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public String getNombre() {
        return nombre;
    }

    /** Nombre legible del tipo de cliente. */
    public abstract String getTipo();

    /** Regla de descuento propia del tipo de cliente (implementada con lambda). */
    public abstract CalculadoraDescuento getReglaDescuento();

    @Override
    public String toString() {
        return nombre + " (" + getTipo() + ")";
    }
}
