package cafeteria.repositorio;

import cafeteria.modelo.Pedido;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Persistencia de pedidos en un archivo CSV (separador ';').
 * Se usa como respaldo cuando la base de datos no esta disponible.
 */
public class CsvPedidoRepository implements PedidoRepository {

    private static final String ENCABEZADO = "fecha;cliente;tipo_cliente;subtotal;descuento;total";
    private final Path archivo;

    public CsvPedidoRepository(String ruta) {
        this.archivo = Paths.get(ruta);
    }

    @Override
    public void guardar(Pedido p) throws PersistenciaException {
        try {
            if (Files.notExists(archivo)) {
                Files.write(archivo, (ENCABEZADO + System.lineSeparator()).getBytes(StandardCharsets.UTF_8));
            }
            String linea = String.format(Locale.US, "%s;%s;%s;%.2f;%.2f;%.2f",
                    p.getFechaTexto(), limpiar(p.getCliente()), p.getTipoCliente(),
                    p.getSubtotal(), p.getDescuento(), p.getTotal());
            // try-with-resources: el writer se cierra automaticamente
            try (BufferedWriter writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8,
                    StandardOpenOption.APPEND)) {
                writer.write(linea);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo escribir en el archivo CSV: " + archivo, e);
        }
    }

    @Override
    public List<Pedido> listarTodos() throws PersistenciaException {
        if (Files.notExists(archivo)) {
            return new java.util.ArrayList<>();
        }
        try (BufferedReader reader = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            // Programacion funcional con Streams: omitir encabezado, parsear y recolectar
            return reader.lines()
                    .skip(1)
                    .filter(linea -> !linea.trim().isEmpty())
                    .map(this::aPedido)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo leer el archivo CSV: " + archivo, e);
        }
    }

    @Override
    public String descripcion() {
        return "Archivo CSV (" + archivo.getFileName() + ")";
    }

    private Pedido aPedido(String linea) {
        String[] c = linea.split(";");
        return new Pedido(c[1], c[2], Double.parseDouble(c[3]), Double.parseDouble(c[4]),
                LocalDateTime.parse(c[0], Pedido.FORMATO_FECHA));
    }

    private String limpiar(String texto) {
        return texto.replace(";", ",");
    }
}
