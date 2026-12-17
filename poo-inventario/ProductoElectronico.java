public class ProductoElectronico extends Producto {
    private String marca;
    private String modelo;

    public ProductoElectronico(String nombre, double precio, int cantidad, String marca, String modelo) {
        super(nombre, precio, cantidad);
        setMarca(marca);
        setModelo(modelo);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Producto electrónico: " + getNombre()
                + " | Marca: " + marca
                + " | Modelo: " + modelo
                + " | Precio: " + getPrecio()
                + " | Cantidad: " + getCantidad());
    }
}
