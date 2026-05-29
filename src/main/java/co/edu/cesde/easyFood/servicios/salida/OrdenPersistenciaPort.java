package co.edu.cesde.easyFood.servicios.salida;

import co.edu.cesde.easyFood.domain.entidades.Orden;
import java.util.List;
import java.util.Optional;

// Puerto de salida: define qué operaciones necesitamos de la base de datos para Orden
public interface OrdenPersistenciaPort {

    Orden guardar(Orden orden);

    Optional<Orden> buscarPorId(int id);


    List<Orden> buscarPorUsuario(int idUsuario); // Buscar todas las órdenes de un usuario (historial de pedidos)

    List<Orden> obtenerTodos();

    Orden actualizar(Orden orden);

    void eliminar(int id);
}
