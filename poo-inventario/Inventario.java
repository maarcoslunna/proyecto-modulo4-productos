import java.util.ArrayList;
import java.util.List;

// Gestiona la colección de productos en memoria mediante un ArrayList
public class Inventario {
    private final ArrayList<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    // Agrega un producto si no es nulo y tiene precio y cantidad válidos
    public boolean agregarProducto(Producto producto) {
        if (producto == null) {
            System.out.println("No se puede agregar un producto nulo.");
            return false;
        }
        if (producto.getPrecio() < 0 || producto.getCantidad() < 0) {
            System.out.println("Precio o cantidad no válidos para: " + producto.getNombre());
            return false;
        }
        productos.add(producto);
        return true;
    }

    // Muestra todos los productos del inventario usando polimorfismo
    public void mostrarProductos() {
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        System.out.println("=== Inventario de productos ===");
        for (Producto producto : productos) {
            producto.mostrarInfo();
        }
    }

    // Busca productos cuyo nombre contenga el texto indicado (ignorando mayúsculas)
    public List<Producto> buscarPorNombre(String nombreBuscado) {
        List<Producto> resultados = new ArrayList<>();
        if (nombreBuscado == null || nombreBuscado.trim().isEmpty()) {
            return resultados;
        }
        String filtro = nombreBuscado.trim().toLowerCase();
        for (Producto producto : productos) {
            if (producto.getNombre() != null && producto.getNombre().toLowerCase().contains(filtro)) {
                resultados.add(producto);
            }
        }
        return resultados;
    }

    // Devuelve el producto con mayor cantidad disponible o null si el inventario está vacío
    public Producto obtenerMayorCantidad() {
        if (productos.isEmpty()) {
            return null;
        }
        Producto mayor = productos.get(0);
        for (int i = 1; i < productos.size(); i++) {
            Producto actual = productos.get(i);
            if (actual.getCantidad() > mayor.getCantidad()) {
                mayor = actual;
            }
        }
        return mayor;
    }
}
