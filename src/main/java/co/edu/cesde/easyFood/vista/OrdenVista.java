package co.edu.cesde.easyFood.vista;

import co.edu.cesde.easyFood.domain.entidades.Orden;
import co.edu.cesde.easyFood.servicios.entrada.OrdenServicio;
import co.edu.cesde.easyFood.utilidades.FormValidador;

import java.util.List;
import java.util.Optional;

// Vista de Orden (pedido)
public class OrdenVista {

    private final OrdenServicio servicio;

    public OrdenVista(OrdenServicio servicio) {
        this.servicio = servicio;
    }

    // Crear una orden nueva (un pedido)
    public void crear() {
        System.out.println("\n=== Crear Orden ===");
        int idUsuario = FormValidador.leerInt("Id del usuario que hace el pedido: ");
        try {
            Orden orden = servicio.crear(idUsuario);
            System.out.println("Orden creada: " + orden);
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listarTodos() {
        System.out.println("\n=== Lista de Órdenes ===");
        List<Orden> ordenes = servicio.obtenerTodos();
        if (ordenes.isEmpty()) {
            System.out.println("No hay órdenes");
        } else {
            ordenes.forEach(System.out::println);
        }
    }

    // Historial de pedidos de un usuario
    public void historialDeUsuario() {
        int idUsuario = FormValidador.leerInt("Id del usuario: ");
        List<Orden> ordenes = servicio.buscarPorUsuario(idUsuario);
        if (ordenes.isEmpty()) {
            System.out.println("Este usuario no tiene pedidos");
        } else {
            System.out.println("\n=== Historial de Pedidos ===");
            ordenes.forEach(System.out::println);
        }
    }

    // Cambiar estado del pedido
    public void cambiarEstado() {
        int idOrden = FormValidador.leerInt("Id de la orden: ");
        String estado = FormValidador.leerString(
                "Nuevo estado (PENDIENTE/CONFIRMADO/PREPARANDO/ENVIANDO/ENTREGADO/CANCELADO): ");
        try {
            Orden orden = servicio.cambiarEstado(idOrden, estado);
            System.out.println("Estado actualizado: " + orden);
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void buscarPorId() {
        int id = FormValidador.leerInt("Ingrese el id de la orden: ");
        Optional<Orden> orden = servicio.buscarPorId(id);

        if (orden.isPresent()) {
            Orden o = orden.get();
            System.out.println(o);
        } else {
            System.out.println("Orden no encontrada");
        }
    }
}
