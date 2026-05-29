package co.edu.cesde.easyFood.domain.entidades;
public class Restaurante {

    // Encapsulamiento
    private int idRestaurante;
    private String nombre;
    private String categoria; // Tipo de comida
    private String descripcion;
    private double calificacion; // Puntuación del restaurante

    // Constructor vacío
    public Restaurante() {
    }

    // Constructor con parámetros (no tiene id porque la base de datos lo crea de forma automatica)
    public Restaurante(String nombre, String categoria, String descripcion, double calificacion) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.calificacion = calificacion;
    }

    // Getters y Setters
    public int getIdRestaurante() {
        return idRestaurante;
    }

    public void setIdRestaurante(int idRestaurante) {
        this.idRestaurante = idRestaurante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    @Override
    public String toString() {
        return "Restaurante{" +
                "idRestaurante=" + idRestaurante +
                ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", calificacion=" + calificacion +
                '}';
    }
}