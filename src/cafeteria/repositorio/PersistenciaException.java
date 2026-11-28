package cafeteria.repositorio;

/** Excepcion propia de la capa de persistencia, para no filtrar detalles tecnicos a la GUI. */
public class PersistenciaException extends Exception {

    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
