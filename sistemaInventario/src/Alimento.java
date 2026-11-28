
/**
 * Subclase que representa productos alimenticios.
 * Incluye lógica de proximidad a caducidad en el cálculo del precio final.
 */
public class Alimento extends Producto implements Descontable {
    private int diasParaCaducar;

    // Inicializa atributos heredados con super() y registra los días restantes de caducidad
    public Alimento(String codigo, String nombre, double precioBase, int stock, int diasParaCaducar) {
        super(codigo, nombre, precioBase, stock);
        this.diasParaCaducar = diasParaCaducar;
    }

    @Override
    public double calcularPrecioFinal() {
        // Liquidación automática si restan 3 días o menos para caducar
        if (diasParaCaducar <= 3) {
            return precioBase * 0.70;
        }
        return precioBase;
    }

    @Override
    public String obtenerDetalle() {
        return "Caduca en: " + diasParaCaducar + " días";
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 70) {
            throw new IllegalArgumentException("En alimentos el descuento debe estar entre 0% y 70%.");
        }
        this.precioBase = this.precioBase * (1 - (porcentaje / 100.0));
    }
}