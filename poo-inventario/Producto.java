// Clase base que representa un producto genérico dentro del inventario
public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    // Constructor que delega en los setters para aplicar las validaciones iniciales
    public Producto(String nombre, double precio, int cantidad) {
        setNombre(nombre);
        setPrecio(precio);
        setCantidad(cantidad);
    }

    public String getNombre() {
        return nombre;
    }

    // Valida que el nombre exista y no esté en blanco antes de asignarlo
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public double getPrecio() {
        return precio;
    }

    // Impide asignar precios negativos
    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Impide asignar cantidades negativas en stock
    public void setCantidad(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        this.cantidad = cantidad;
    }

    // Muestra los datos básicos del producto; puede sobrescribirse en subclases
    public void mostrarInfo() {
        System.out.println("Producto: " + nombre + " | Precio: " + precio + " | Cantidad: " + cantidad);
    }
}
