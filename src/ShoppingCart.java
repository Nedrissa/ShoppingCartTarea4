import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona los productos de un carrito de la compra.
 */
public class ShoppingCart {

    private final List<Producto> productos = new ArrayList<>();

    /**
     * Añade un producto al carrito.
     */
    public void agregarProducto(String nombre, double precio, String categoria) {
        if (nombre != null && categoria != null) {
            productos.add(new Producto(nombre, precio, categoria));
        }
    }

    /**
     * Elimina todos los productos que tengan el nombre indicado.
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
     */
    public double calcularTotal() {
        double total = 0;

        for (Producto producto : productos) {
            total = total + producto.getPrecio();
        }

        return total;
    }

    /**
     * Calcula el total de los productos de una categoría.
     */
    public double calcularTotalPorCategoria(String categoriaBuscada) {
        if (categoriaBuscada == null) {
            return 0;
        }

        double total = 0;

        for (Producto producto : productos) {
            if (producto.getCategoria().equalsIgnoreCase(categoriaBuscada)) {
                total = total + producto.getPrecio();
            }
        }

        return total;
    }

    /**
     * Devuelve el índice del producto más caro.
     * Si el carrito está vacío, devuelve -1.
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
     * Muestra por pantalla el ticket del carrito.
     */
    public void mostrarTicket() {
        mostrarLineaTicket("===== CARRITO DE LA COMPRA =====");

        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);


            /**
             * Muestra una línea del ticket con los datos de un producto.
             *
             * @param i posición del producto, empezando en cero
             * @param producto producto que se muestra
             */
            mostrarLineaTicket((i + 1) + ". " + producto.getNombre()
                    + " - " + producto.getPrecio() + " €"
                    + " (" + producto.getCategoria() + ")");
        }

        mostrarLineaTicket("--------------------------------");
        mostrarLineaTicket("TOTAL: " + calcularTotal() + " €");
        mostrarLineaTicket("================================");
    }

    private static void mostrarLineaTicket(String i) {
        System.out.println(i);
    }

    /**
     * Ejecuta un ejemplo de uso del carrito.
     */
    public static void main(String[] args) {
        ShoppingCart carrito = new ShoppingCart();

        carrito.agregarProducto("Teclado", 25.99, "Informática");
        carrito.agregarProducto("Monitor", 199.99, "Informática");
        carrito.agregarProducto("Libro Java", 35.50, "Libros");
        carrito.agregarProducto("Ratón", 15.00, "Informática");

        carrito.mostrarTicket();

        double totalLibros = carrito.calcularTotalPorCategoria("Libros");
        mostrarLineaTicket("Total en libros: " + totalLibros + " €");

        int indiceMasCaro = carrito.buscarIndiceProductoMasCaro();
        if (indiceMasCaro != -1) {
            Producto producto = carrito.productos.get(indiceMasCaro);

            mostrarLineaTicket("Producto más caro: "
                    + producto.getNombre()
                    + " (" + producto.getPrecio() + " €)");
        }

        System.out.println();
        mostrarLineaTicket("Eliminando 'Ratón' del carrito...");
        carrito.eliminarProductoPorNombre("Ratón");

        carrito.mostrarTicket();
    }
}