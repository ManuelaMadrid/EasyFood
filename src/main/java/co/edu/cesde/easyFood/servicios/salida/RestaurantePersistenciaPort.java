package co.edu.cesde.easyFood.servicios.salida;

import co.edu.cesde.easyFood.domain.entidades.Restaurante;
import java.util.List;
import java.util.Optional;

// Puerto de salida: define qué operaciones necesitamos de la base de datos para Restaurante
public interface RestaurantePersistenciaPort {

    Restaurante guardar(Restaurante restaurante);
    Optional<Restaurante> buscarPorId(int id);
    List<Restaurante> obtenerTodos();
    Restaurante actualizar(Restaurante restaurante);
    void eliminar(int id);
}
