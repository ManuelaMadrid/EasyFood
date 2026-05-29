package co.edu.cesde.easyFood.servicios.impl;

import co.edu.cesde.easyFood.domain.entidades.Restaurante;
import co.edu.cesde.easyFood.servicios.entrada.RestauranteServicio;
import co.edu.cesde.easyFood.servicios.salida.RestaurantePersistenciaPort;

import java.util.List;
import java.util.Optional;

// Implementación del servicio Restaurante
public class RestauranteServicioImpl implements RestauranteServicio {

    private final RestaurantePersistenciaPort persistencia;

    public RestauranteServicioImpl(RestaurantePersistenciaPort persistencia) {
        this.persistencia = persistencia;
    }

    @Override
    public Restaurante crear(String nombre, String categoria, String descripcion, double calificacion) {
        Restaurante restaurante = new Restaurante(nombre, categoria, descripcion, calificacion);
        return persistencia.guardar(restaurante);
    }

    @Override
    public Optional<Restaurante> buscarPorId(int id) {
        return persistencia.buscarPorId(id);
    }

    @Override
    public List<Restaurante> obtenerTodos() {
        return persistencia.obtenerTodos();
    }

    @Override
    public Restaurante actualizar(int id, String nombre, String categoria, String descripcion, double calificacion) {
        Restaurante restaurante = persistencia.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Restaurante no encontrado con id: " + id));

        restaurante.setNombre(nombre);
        restaurante.setCategoria(categoria);
        restaurante.setDescripcion(descripcion);
        restaurante.setCalificacion(calificacion);
        return persistencia.actualizar(restaurante);
    }

    @Override
    public void eliminar(int id) {
        persistencia.eliminar(id);
    }
}
