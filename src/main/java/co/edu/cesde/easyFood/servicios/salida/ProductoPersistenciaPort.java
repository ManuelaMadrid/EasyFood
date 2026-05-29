package co.edu.cesde.easyFood.servicios.salida;

import co.edu.cesde.easyFood.domain.entidades.Producto;
import java.util.List;
import java.util.Optional;

// Puerto de salida: define qué operaciones necesitamos de la base de datos para Producto
public interface ProductoPersistenciaPort {

    Producto guardar(Producto producto);

    Optional<Producto> buscarPorId(int id);

    List<Producto> buscarPorRestaurante(int idRestaurante); // Buscar todos los productos de un restaurante específico

    List<Producto> obtenerTodos();

    Producto actualizar(Producto producto);

    void eliminar(int id);
}
