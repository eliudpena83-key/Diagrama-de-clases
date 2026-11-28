
/**
 * Subclase que representa productos electrónicos.
 * Hereda de Producto e implementa Descontable.
 */
public class Electronico extends Producto implements Descontable {
    private int mesesGarantia;

    // Inicializa atributos heredados con super() y guarda la garantía propia del producto
    public Electronico(String codigo, String nombre, double precioBase, int stock, int mesesGarantia) {
        super(codigo, nombre, precioBase, stock);
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public double calcularPrecioFinal() {
        // Ejemplo: 16% de cargo sobre el precio base actual
        return precioBase * 1.16;
    }

    @Override
    public String obtenerDetalle() {
        return "Garantía: " + mesesGarantia + " meses";
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 50) {
            throw new IllegalArgumentException("En electrónicos el descuento debe estar entre 0% y 50%.");
        }
        this.precioBase = this.precioBase * (1 - (porcentaje / 100.0));
    }
}