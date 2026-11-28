package cafeteria.modelo;

import cafeteria.descuento.CalculadoraDescuento;
import cafeteria.descuento.PoliticasDescuento;

/** Estudiante: 15 % de descuento sobre el subtotal. */
public class ClienteEstudiante extends Cliente {

    public static final double TASA = 0.15;

    public ClienteEstudiante(String nombre) {
        super(nombre);
    }

    @Override
    public String getTipo() {
        return "Estudiante";
    }

    @Override
    public CalculadoraDescuento getReglaDescuento() {
        return PoliticasDescuento.porcentaje(TASA);
    }
}
