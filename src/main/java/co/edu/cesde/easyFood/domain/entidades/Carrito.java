package co.edu.cesde.easyFood.domain.entidades;

import java.time.LocalDateTime;

// Asociación: el carrito de compras temporal le pertenece a un usuario
// El carrito es temporal proque cuando el usuario confirma el pedido, se vuelve una orden

public class Carrito {

    private int idCarrito;
    private LocalDateTime fechaCreacion; // Cuando se creo el carrito
    private double total;
    private Usuario usuario; // Asociación: de quién es este carrito

    // Constructor vacío
    public Carrito() {
    }

    // Constructor con parámetros
    public Carrito(LocalDateTime fechaCreacion, double total, Usuario usuario) {
        this.fechaCreacion = fechaCreacion;
        this.total = total;
        this.usuario = usuario;
    }

    // Getters y Setters
    public int getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(int idCarrito) {
        this.idCarrito = idCarrito;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "Carrito{" +
                "idCarrito=" + idCarrito +
                ", fechaCreacion=" + fechaCreacion +
                ", total=" + total +
                ", usuario=" + usuario.getNombre() +
                '}';
    }
}
