package co.edu.cesde.easyFood.domain.entidades;

// Clase OrdenItem: un producto específico dentro de una orden
// Composición: un OrdenItem no puede existir sin su orden
// Ejemplo: si pediste 2 hamburguesas y 1 pizza, eso son 2 OrdenItems
public class OrdenItem {

    private int idOrdenItem;
    private int cantidad;
    private double precio;
    private double subtotal; // cantidad * precio
    private Orden orden; // Composición: a qué orden pertenece este item
    private Producto producto; // Asociación: qué producto es

    // Constructor vacío
    public OrdenItem() {
    }

    // Constructor con parámetros
    public OrdenItem(int cantidad, double precio, double subtotal, Orden orden, Producto producto) {
        this.cantidad = cantidad;
        this.precio = precio;
        this.subtotal = subtotal;
        this.orden = orden;
        this.producto = producto;
    }

    // Método de negocio para calcular el subtotal de forma automatica
    public double calcularSubtotal() {
        this.subtotal = this.cantidad * this.precio;
        return this.subtotal;
    }

    // Getters y Setters

    public int getIdOrdenItem() {
        return idOrdenItem;
    }

    public void setIdOrdenItem(int idOrdenItem) {
        this.idOrdenItem = idOrdenItem;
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

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public Orden getOrden() {
        return orden;
    }

    public void setOrden(Orden orden) {
        this.orden = orden;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    @Override
    public String toString() {
        return "OrdenItem{" +
                "idOrdenItem=" + idOrdenItem +
                ", producto=" + producto.getNombre() +
                ", cantidad=" + cantidad +
                ", precio=" + precio +
                ", subtotal=" + subtotal +
                '}';
    }
}
