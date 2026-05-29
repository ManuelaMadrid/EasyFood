package co.edu.cesde.easyFood.domain.entidades;

// Clase CarritoItem: un producto dentro del carrito de compras
// Composición: un CarritoItem NO puede existir sin su Carrito
// Cuando el usuario agrega una producto al carrito, se crea un CarritoItem
public class CarritoItem {

    private int idCarritoItem;
    private int cantidad;
    private double precio;
    private Carrito carrito; // Composición: a qué carrito pertenece
    private Producto producto; // ASOCIACIÓN: qué producto es

    // Constructor vacío
    public CarritoItem() {
    }

    // Constructor con parámetros
    public CarritoItem(int cantidad, double precio, Carrito carrito, Producto producto) {
        this.cantidad = cantidad;
        this.precio = precio;
        this.carrito = carrito;
        this.producto = producto;
    }

    // Método de negocio: calcula el subtotal de este item
    public double calcularSubtotal() {
        return this.cantidad * this.precio;
    }

    // Getters y Setters
    public int getIdCarritoItem() {
        return idCarritoItem;
    }

    public void setIdCarritoItem(int idCarritoItem) {
        this.idCarritoItem = idCarritoItem;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Carrito getCarrito() {
        return carrito;
    }

    public void setCarrito(Carrito carrito) {
        this.carrito = carrito;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    @Override
    public String toString() {
        return "CarritoItem{" +
                "idCarritoItem=" + idCarritoItem +
                ", producto=" + producto.getNombre() +
                ", cantidad=" + cantidad +
                ", precio=" + precio +
                ", subtotal=" + calcularSubtotal() +
                '}';
    }
}
