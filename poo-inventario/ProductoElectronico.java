// Subclase de Producto que añade atributos específicos de artículos electrónicos
public class ProductoElectronico extends Producto {
    private String marca;
    private String modelo;

    // Inicializa los atributos heredados con super(...) y valida marca y modelo
    public ProductoElectronico(String nombre, double precio, int cantidad, String marca, String modelo) {
        super(nombre, precio, cantidad);
        setMarca(marca);
        setModelo(modelo);
    }

    public String getMarca() {
        return marca;
    }

    // Impide asignar una marca nula o vacía
    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    // Impide asignar un modelo nulo o vacío
    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    // Sobrescribe mostrarInfo() para incluir marca, modelo y datos del producto base
    @Override
    public void mostrarInfo() {
        System.out.println("Producto electrónico: " + getNombre()
                + " | Marca: " + marca
                + " | Modelo: " + modelo
                + " | Precio: " + getPrecio()
                + " | Cantidad: " + getCantidad());
    }
}
