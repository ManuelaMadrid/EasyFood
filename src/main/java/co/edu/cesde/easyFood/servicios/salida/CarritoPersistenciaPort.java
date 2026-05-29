package co.edu.cesde.easyFood.servicios.salida;

import co.edu.cesde.easyFood.domain.entidades.Carrito;
import java.util.Optional;

// Puerto de salida: define qué operaciones necesitamos de la base de datos para Carrito
public interface CarritoPersistenciaPort {

    Carrito guardar(Carrito carrito);

    Optional<Carrito> buscarPorUsuario(int idUsuario);  // Buscar el carrito de un usuario (cada usuario tiene máximo un carrito activo)

    Carrito actualizar(Carrito carrito);

    void eliminar(int id);
}
