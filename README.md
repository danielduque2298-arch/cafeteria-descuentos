# Cafetería – Gestión de descuentos (AA4 Proyecto integrador)

Aplicación de escritorio en **Java puro (sin frameworks)** que calcula y registra los descuentos de los pedidos de la cafetería.

| Requisito de la rúbrica | Dónde está |
|---|---|
| Herencia y polimorfismo | `modelo/Cliente` (abstracta) → `ClienteRegular`, `ClienteEstudiante`, `ClienteDocente` |
| SOLID / bajo acoplamiento | `PedidoService` depende de la interfaz `PedidoRepository` (DIP); nuevos tipos de cliente sin tocar el servicio (OCP) |
| Interfaz funcional + lambda | `descuento/CalculadoraDescuento` (`@FunctionalInterface`), lambdas en `PoliticasDescuento` y `PedidoService.reglaPara` |
| JDBC + try-with-resources | `repositorio/ConexionBD`, `JdbcPedidoRepository` |
| `ClassNotFoundException` y `SQLException` | `ConexionBD.probarConexion()` (se ejecuta al iniciar en `App.main`) |
| Persistencia CSV | `repositorio/CsvPedidoRepository` → `pedidos.csv` |
| Swing: `JTextField`, `JButton`, `JTextArea`, `ActionListener` | `ui/VentanaCafeteria` |
| Diagrama UML | `docs/diagrama_uml.png` |

## Reglas de descuento
- Estudiante: 15 % · Docente: 10 % · Regular: 0 %
- Promoción: +5 % si el pedido es de **$20 o más**
- Tope máximo: 30 % del subtotal

## Ejecutar sin compilar
Requiere Java 8 o superior. Doble clic en `CafeteriaDescuentos.jar`, o desde una terminal:
```powershell
java -jar CafeteriaDescuentos.jar
```

## Compilar y ejecutar (PowerShell)
```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out cafeteria.App
```

Con MySQL (opcional): ejecutar `sql/cafeteria.sql`, descargar `mysql-connector-j.jar` y ejecutar
```powershell
java -cp "out;mysql-connector-j.jar" cafeteria.App
```
Si no hay driver o servidor, la aplicación **no colapsa**: muestra el motivo y guarda en `pedidos.csv`.

En NetBeans / IntelliJ / Eclipse: crear un proyecto Java vacío y copiar la carpeta `src/cafeteria`.

## Subir a GitHub con más de 3 commits
```powershell
git init
git add .gitignore README.md src/cafeteria/modelo
git commit -m "Modelo: jerarquia de clientes y entidad Pedido"
git add src/cafeteria/descuento src/cafeteria/servicio
git commit -m "Descuentos con interfaz funcional y lambdas"
git add src/cafeteria/repositorio sql
git commit -m "Persistencia JDBC con try-with-resources y respaldo CSV"
git add src/cafeteria/ui src/cafeteria/App.java
git commit -m "Interfaz grafica Swing con ActionListener"
git add docs evidencias pedidos.csv
git commit -m "Diagrama UML, evidencias y datos CSV"
git branch -M main
git remote add origin https://github.com/danielduque2298-arch/cafeteria-descuentos.git
git push -u origin main
```
