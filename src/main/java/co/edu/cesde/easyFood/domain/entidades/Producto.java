package co.edu.cesde.easyFood.domain.entidades;

// Relación de composición: un producto NO puede existir sin un restaurante
// Por eso tiene un atributo de tipo Restaurante, no solo el id
public class Producto {

    private int idProducto;
    private String nombre;
    private String descripcion;
    private double precio;
    private String imagenUrl;
    private boolean disponible;
    private Restaurante restaurante;  // Composición: este producto pertenece a un restaurante

    public Producto() {
    }

    public Producto(String nombre, String descripcion, double precio, String imagenUrl, boolean disponible, co.edu.cesde.easyFood.domain.entidades.Restaurante restaurante) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.imagenUrl = imagenUrl;
        this.disponible = disponible;
        this.restaurante = restaurante;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + idProducto +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", disponible=" + disponible +
                ", restaurante=" + restaurante.getNombre() +
                '}';
    }
}