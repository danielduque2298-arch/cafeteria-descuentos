package cafeteria.modelo;

import cafeteria.descuento.CalculadoraDescuento;

/** Cliente sin beneficio por tipo: 0 % de descuento base. */
public class ClienteRegular extends Cliente {

    public ClienteRegular(String nombre) {
        super(nombre);
    }

    @Override
    public String getTipo() {
        return "Regular";
    }

    @Override
    public CalculadoraDescuento getReglaDescuento() {
        return CalculadoraDescuento.sinDescuento();
    }
}
