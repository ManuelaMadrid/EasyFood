package co.edu.cesde.easyFood.servicios.entrada;

import co.edu.cesde.easyFood.domain.entidades.Orden;
import java.util.List;
import java.util.Optional;

// Puerto de entrada: define qué acciones puede realizar el sistema con órdenes o pedidos
public interface OrdenServicio {

    Orden crear(int idUsuario);// Crear un pedido nuevo para un usuario

    Optional<Orden> buscarPorId(int id);

    List<Orden> buscarPorUsuario(int idUsuario);// Ver historial de pedidos de un usuario

    List<Orden> obtenerTodos();

    Orden cambiarEstado(int idOrden, String nuevoEstado); // Cambiar el estado del pedido

    void eliminar(int id);
}
