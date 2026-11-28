
/**
 * Clase abstracta que representa un producto genérico dentro del inventario.
 * Centraliza atributos comunes y declara métodos abstractos para forzar
 * comportamientos específicos en cada tipo de producto (polimorfismo).
 */
public abstract class Producto {
    // Atributos protegidos accesibles por las subclases directas
    protected String codigo;
    protected String nombre;
    protected double precioBase;
    protected int stock;

    // Valida datos iniciales e inicializa los atributos comunes de cualquier producto
    public Producto(String codigo, String nombre, double precioBase, int stock) {
        if (precioBase < 0 || stock < 0) {
            throw new IllegalArgumentException("El precio base y el stock no pueden ser negativos.");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    /**
     * Calcula el precio final aplicando reglas propias de cada subclase
     * (impuestos, ajustes por caducidad, etc.).
     */
    public abstract double calcularPrecioFinal();

    /**
     * Devuelve una descripción específica con los atributos particulares del producto.
     */
    public abstract String obtenerDetalle();

    /**
     * Método concreto reutilizable que invoca métodos abstractos de forma polimórfica.
     */
    public void mostrarResumen() {
        System.out.printf("[%s] %s | Stock: %d | Precio final: $%.2f | %s%n",
                codigo, nombre, stock, calcularPrecioFinal(), obtenerDetalle());
    }
}