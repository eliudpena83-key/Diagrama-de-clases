
/**
 * Subclase que representa prendas de vestir.
 * Especializa los métodos abstractos de Producto e implementa Descontable.
 */
public class Ropa extends Producto implements Descontable {
    private String talla;
    private String material;

    // Inicializa atributos heredados con super() y asigna talla y material de la prenda
    public Ropa(String codigo, String nombre, double precioBase, int stock, String talla, String material) {
        super(codigo, nombre, precioBase, stock);
        this.talla = talla;
        this.material = material;
    }

    @Override
    public double calcularPrecioFinal() {
        // La ropa no tiene recargo extra ni ajuste por caducidad; parte directo del precioBase
        return precioBase;
    }

    @Override
    public String obtenerDetalle() {
        return "Talla: " + talla + ", Material: " + material;
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 80) {
            throw new IllegalArgumentException("En ropa el descuento debe estar entre 0% y 80%.");
        }
        this.precioBase = this.precioBase * (1 - (porcentaje / 100.0));
    }
}