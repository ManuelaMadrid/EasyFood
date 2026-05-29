package co.edu.cesde.easyFood.domain.entidades;

import co.edu.cesde.easyFood.domain.enums.EstadoOrden;
import java.time.LocalDateTime;

// Asociación: la orden conoce al usuario, pero el usuario existe sin la orden
public class Orden {

    private int idOrden;
    private LocalDateTime fecha; // Fecha y hora del pedido
    private EstadoOrden estado; // Enum para restringir los estados válidos
    private double total;
    private Usuario usuario; // Asociación: el usuario que hizo el pedido

    // Constructor vacío
    public Orden() {
    }

    // Constructor con parámetros sin id porque los hace la base de datos
    public Orden(LocalDateTime fecha, EstadoOrden estado, double total, Usuario usuario) {
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
        this.usuario = usuario;
    }

    // Getters y Setters

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public EstadoOrden getEstado() {
        return estado;
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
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
        return "Orden{" +
                "idOrden=" + idOrden +
                ", fecha=" + fecha +
                ", estado=" + estado +
                ", total=" + total +
                ", usuario=" + usuario.getNombre() +
                '}';
    }
}
