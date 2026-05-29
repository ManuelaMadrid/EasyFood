package co.edu.cesde.easyFood.servicios.entrada;

import co.edu.cesde.easyFood.domain.entidades.Restaurante;
import java.util.List;
import java.util.Optional;

// Puerto de entrada: define qué acciones puede realizar el sistema con restaurantes
public interface RestauranteServicio {

    Restaurante crear(String nombre, String categoria, String descripcion, double calificacion);

    Optional<Restaurante> buscarPorId(int id);

    List<Restaurante> obtenerTodos();

    Restaurante actualizar(int id, String nombre, String categoria, String descripcion, double calificacion);

    void eliminar(int id);
}
