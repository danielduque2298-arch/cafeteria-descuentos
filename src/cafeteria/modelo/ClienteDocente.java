package cafeteria.modelo;

import cafeteria.descuento.CalculadoraDescuento;
import cafeteria.descuento.PoliticasDescuento;

/** Docente o personal administrativo: 10 % de descuento sobre el subtotal. */
public class ClienteDocente extends Cliente {

    public static final double TASA = 0.10;

    public ClienteDocente(String nombre) {
        super(nombre);
    }

    @Override
    public String getTipo() {
        return "Docente";
    }

    @Override
    public CalculadoraDescuento getReglaDescuento() {
        return PoliticasDescuento.porcentaje(TASA);
    }
}
