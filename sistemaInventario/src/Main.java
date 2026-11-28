
import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal para demostrar el polimorfismo en el inventario
 * y validar cálculos mediante pruebas sencillas.
 */
public class Main {
    public static void main(String[] args) {
        // Lista polimórfica: referencias de tipo Producto apuntando a subclases concretas
        List<Producto> inventario = new ArrayList<>();
        inventario.add(new Electronico("ELE-001", "Multímetro Digital", 850.00, 12, 24));
        inventario.add(new Alimento("ALI-002", "Leche Entera 1L", 28.00, 40, 2));
        inventario.add(new Ropa("ROP-003", "Chamarra Rompevientos", 600.00, 15, "L", "Poliéster"));

        System.out.println("=== REPORTE INICIAL (POLIMORFISMO) ===");
        double valorTotalInventario = 0.0;

        for (Producto p : inventario) {
            // Cada subclase ejecuta su propia versión de calcularPrecioFinal() y obtenerDetalle()
            p.mostrarResumen();
            valorTotalInventario += p.calcularPrecioFinal() * p.getStock();
        }
        System.out.printf("Valor total del inventario: $%.2f%n%n", valorTotalInventario);

        // Aplicar descuento uniforme mediante la interfaz Descontable (modifica precioBase en el objeto)
        System.out.println("=== APLICANDO 10% DE DESCUENTO A DESCONTABLES ===");
        for (Producto p : inventario) {
            if (p instanceof Descontable) {
                ((Descontable) p).aplicarDescuento(10.0);
            }
            p.mostrarResumen();
        }

        // Pruebas rápidas de verificación (ejecutar con bandera -ea)
        ejecutarPruebas();
    }

    private static void ejecutarPruebas() {
        Producto elec = new Electronico("T-1", "Sensor", 100.0, 1, 12);
        // 100 * 1.16 = 116.0
        assert Math.abs(elec.calcularPrecioFinal() - 116.0) < 0.001 : "Error en cálculo de Electronico";

        Producto aliCaducidad = new Alimento("T-2", "Yogurt", 20.0, 1, 1);
        // 20 * 0.70 (por caducar en 1 día) = 14.0
        assert Math.abs(aliCaducidad.calcularPrecioFinal() - 14.0) < 0.001 : "Error en liquidación de Alimento";

        ((Descontable) aliCaducidad).aplicarDescuento(50.0);
        // Nuevo precioBase = 10.0 -> con liquidación 0.70 = 7.0
        assert Math.abs(aliCaducidad.calcularPrecioFinal() - 7.0) < 0.001 : "Error al aplicar descuento en Alimento";

        System.out.println("\nPruebas ejecutadas correctamente.");
    }
}