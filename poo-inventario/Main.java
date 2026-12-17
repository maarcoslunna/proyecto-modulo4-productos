import java.util.List;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        Producto cuaderno = new Producto("Cuaderno A4", 4.50, 25);
        Producto raton = new ProductoElectronico("Ratón inalámbrico", 19.99, 40, "Logitech", "M185");
        Producto portatil = new ProductoElectronico("Portátil 15", 699.00, 12, "Lenovo", "IdeaPad 3");

        inventario.agregarProducto(cuaderno);
        inventario.agregarProducto(raton);
        inventario.agregarProducto(portatil);

        try {
            Producto productoInvalido = new Producto("Teclado", -10.0, 5);
            inventario.agregarProducto(productoInvalido);
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado al crear producto: " + e.getMessage());
        }

        try {
            cuaderno.setCantidad(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado al actualizar cantidad: " + e.getMessage());
        }

        System.out.println();
        inventario.mostrarProductos();

        System.out.println("\n=== Búsqueda por nombre ('portátil') ===");
        List<Producto> encontrados = inventario.buscarPorNombre("portátil");
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            for (Producto p : encontrados) {
                p.mostrarInfo();
            }
        }

        System.out.println("\n=== Producto con mayor cantidad ===");
        Producto mayorStock = inventario.obtenerMayorCantidad();
        if (mayorStock != null) {
            mayorStock.mostrarInfo();
        }
    }
}
