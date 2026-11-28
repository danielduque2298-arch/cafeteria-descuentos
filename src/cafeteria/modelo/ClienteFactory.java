package cafeteria.modelo;

/**
 * Fabrica simple que crea el tipo de cliente correcto a partir de su nombre de tipo.
 * Centraliza la creacion de objetos y desacopla la GUI de las subclases concretas.
 */
public final class ClienteFactory {

    public static final String[] TIPOS = {"Regular", "Estudiante", "Docente"};

    private ClienteFactory() {
    }

    public static Cliente crear(String tipo, String nombre) {
        switch (tipo) {
            case "Estudiante":
                return new ClienteEstudiante(nombre);
            case "Docente":
                return new ClienteDocente(nombre);
            case "Regular":
                return new ClienteRegular(nombre);
            default:
                throw new IllegalArgumentException("Tipo de cliente desconocido: " + tipo);
        }
    }
}
