/**
 * Representa un producto del carrito con su nombre, precio y categoría.
 */
public class Producto {

    /** Nombre del producto. */
    private final String nombre;

    /** Precio del producto en euros. */
    private final double precio;

    /** Categoría del producto. */
    private final String categoria;

    /**
     * Crea un producto.
     *
     * @param nombre nombre del producto
     * @param precio precio del producto en euros
     * @param categoria categoría del producto
     */
    public Producto(String nombre, double precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    /**
     * Devuelve el nombre del producto.
     *
     * @return nombre del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el precio del producto.
     *
     * @return precio en euros
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Devuelve la categoría del producto.
     *
     * @return categoría del producto
     */
    public String getCategoria() {
        return categoria;
    }
}