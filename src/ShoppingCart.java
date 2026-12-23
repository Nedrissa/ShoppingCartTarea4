import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * Gestiona los productos de un carrito de la compra.
 */
public class ShoppingCart {

    /**
     * Lista de productos del carrito.
     */
    private final List<Producto> productos = new ArrayList<>();

    /**
     * Crea un carrito vacío.
     */
    public ShoppingCart() {
    }

    /**
     * Añade un producto al carrito.
     * Si el nombre o la categoría son nulos, no se añade.
     *
     * @param nombre nombre del producto
     * @param precio precio del producto en euros
     * @param categoria categoría del producto
     */
    public void agregarProducto(String nombre, double precio, String categoria) {
        if (nombre != null && categoria != null) {
            productos.add(new Producto(nombre, precio, categoria));
        }
    }

    /**
     * Elimina todos los productos que tengan el nombre indicado.
     * La comparación no distingue mayúsculas de minúsculas.
     *
     * @param nombre nombre de los productos que se eliminarán;
     *               si es nulo, no se realiza ninguna eliminación
     */
    public void eliminarProductoPorNombre(String nombre) {
        if (nombre == null) {
            return;
        }

        productos.removeIf(producto ->
                nombre.equalsIgnoreCase(producto.getNombre()));
    }

    /**
     * Calcula el precio total del carrito.
     *
     * @return suma de los precios de todos los productos
     */
    public double calcularTotal() {
        return sumarPrecios(productos.stream());
    }

    /**
     * Calcula el total de los productos de una categoría.
     * La comparación no distingue mayúsculas de minúsculas.
     *
     * @param categoriaBuscada categoría que se desea consultar
     * @return total de la categoría, o cero si es nula
     *         o no tiene productos
     */
    public double calcularTotalPorCategoria(String categoriaBuscada) {
        if (categoriaBuscada == null) {
            return 0;
        }

        return sumarPrecios(productos.stream()
                .filter(producto ->
                        producto.getCategoria()
                                .equalsIgnoreCase(categoriaBuscada)));
    }

    /**
     * Suma los precios de los productos recibidos.
     *
     * @param seleccion productos cuyos precios se suman
     * @return suma de sus precios
     */
    private double sumarPrecios(Stream<Producto> seleccion) {
        return seleccion.sequential()
                .mapToDouble(Producto::getPrecio)
                .reduce(0.0, (total, precio) -> total + precio);
    }

    /**
     * Busca la posición del producto más caro.
     * Si varios productos tienen el mismo precio máximo,
     * devuelve la posición del primero.
     *
     * @return índice del producto más caro,
     *         o -1 si el carrito está vacío
     */
    public int buscarIndiceProductoMasCaro() {
        if (productos.isEmpty()) {
            return -1;
        }

        int indiceMasCaro = 0;
        double precioMasAlto = productos.get(0).getPrecio();

        for (int i = 1; i < productos.size(); i++) {
            double precioActual = productos.get(i).getPrecio();

            if (precioActual > precioMasAlto) {
                precioMasAlto = precioActual;
                indiceMasCaro = i;
            }
        }

        return indiceMasCaro;
    }

    /**
     * Muestra por pantalla los productos del carrito y su total.
     */
    public void mostrarTicket() {
        System.out.println("===== CARRITO DE LA COMPRA =====");

        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            mostrarLineaTicket(i, producto);
        }

        System.out.println("--------------------------------");
        System.out.println("TOTAL: " + calcularTotal() + " €");
        System.out.println("================================");
    }

    /**
     * Muestra una línea del ticket con los datos de un producto.
     *
     * @param i posición del producto, empezando en cero
     * @param producto producto que se muestra
     */
    private static void mostrarLineaTicket(int i, Producto producto) {
        System.out.println((i + 1) + ". " + producto.getNombre()
                + " - " + producto.getPrecio() + " €"
                + " (" + producto.getCategoria() + ")");
    }

    /**
     * Ejecuta un ejemplo de uso del carrito.
     *
     * @param args argumentos de la línea de comandos; no se utilizan
     */
    public static void main(String[] args) {
        ShoppingCart carrito = new ShoppingCart();

        carrito.agregarProducto("Teclado", 25.99, "Informática");
        carrito.agregarProducto("Monitor", 199.99, "Informática");
        carrito.agregarProducto("Libro Java", 35.50, "Libros");
        carrito.agregarProducto("Ratón", 15.00, "Informática");

        carrito.mostrarTicket();

        double totalLibros = carrito.calcularTotalPorCategoria("Libros");
        System.out.println("Total en libros: " + totalLibros + " €");

        int indiceMasCaro = carrito.buscarIndiceProductoMasCaro();

        if (indiceMasCaro != -1) {
            Producto producto = carrito.productos.get(indiceMasCaro);

            System.out.println("Producto más caro: "
                    + producto.getNombre()
                    + " (" + producto.getPrecio() + " €)");
        }

        System.out.println();
        System.out.println("Eliminando 'Ratón' del carrito...");
        carrito.eliminarProductoPorNombre("Ratón");

        carrito.mostrarTicket();
    }
}