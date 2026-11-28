
/**
 * Interfaz que define el comportamiento de descuento para productos elegibles.
 * Permite aplicar descuentos de forma uniforme sin importar la clase concreta.
 */
public interface Descontable {
    /**
     * Aplica un porcentaje de descuento al precio base del producto.
     * @param porcentaje valor entre 0 y 100 (ejemplo: 15 para 15%).
     */
    void aplicarDescuento(double porcentaje);
}