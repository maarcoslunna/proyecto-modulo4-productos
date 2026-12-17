import java.util.List;

// Punto de entrada para probar la POO, la validación y las operaciones del inventario
public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        // Instancias base y subclases tratadas polimórficamente como Producto
        Producto cuaderno = new Producto("Cuaderno A4", 4.50, 25);
        Producto raton = new ProductoElectronico("Ratón inalámbrico", 19.99, 40, "Logitech", "M185");
        Producto portatil = new ProductoElectronico("Portátil 15", 699.00, 12, "Lenovo", "IdeaPad 3");

        inventario.agregarProducto(cuaderno);
        inventario.agregarProducto(raton);
        inventario.agregarProducto(portatil);

        // Comprueba que no se admitan precios negativos al crear un producto
        try {
            Producto productoInvalido = new Producto("Teclado", -10.0, 5);
            inventario.agregarProducto(productoInvalido);
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado al crear producto: " + e.getMessage());
        }

        // Comprueba que no se permita asignar una cantidad negativa tras crearlo
        try {
            cuaderno.setCantidad(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado al actualizar cantidad: " + e.getMessage());
        }

        System.out.println();
        inventario.mostrarProductos();

        // Busca productos por coincidencia parcial de nombre
        System.out.println("\n=== Búsqueda por nombre ('portátil') ===");
        List<Producto> encontrados = inventario.buscarPorNombre("portátil");
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            for (Producto p : encontrados) {
                p.mostrarInfo();
            }
        }

        // Consulta el producto con mayor cantidad disponible en el inventario
        System.out.println("\n=== Producto con mayor cantidad ===");
        Producto mayorStock = inventario.obtenerMayorCantidad();
        if (mayorStock != null) {
            mayorStock.mostrarInfo();
        }
    }
}
