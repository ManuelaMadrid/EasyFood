package co.edu.cesde.easyFood.servicios.entrada;

import co.edu.cesde.easyFood.domain.entidades.Producto;
import java.util.List;
import java.util.Optional;

// Puerto de entrada: define qué acciones puede realizar el sistema con productos
public interface ProductoServicio {

    // El usuario pasa el idRestaurante, el servicio busca el restaurante completo
    Producto crear(String nombre, String descripcion, double precio, String imagenUrl, boolean disponible, int idRestaurante);

    Optional<Producto> buscarPorId(int id);

    List<Producto> buscarPorRestaurante(int idRestaurante); // Ver el menú de un restaurante

    List<Producto> obtenerTodos();

    Producto actualizar(int id, String nombre, String descripcion, double precio, String imagenUrl, boolean disponible, int idRestaurante);

    void eliminar(int id);
}
