package co.edu.cesde.easyFood.servicios.impl;

import co.edu.cesde.easyFood.domain.entidades.Orden;
import co.edu.cesde.easyFood.domain.entidades.Usuario;
import co.edu.cesde.easyFood.domain.enums.EstadoOrden;
import co.edu.cesde.easyFood.servicios.entrada.OrdenServicio;
import co.edu.cesde.easyFood.servicios.salida.OrdenPersistenciaPort;
import co.edu.cesde.easyFood.servicios.salida.UsuarioPersistenciaPort;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// Implementación del servicio Orden (pedido)
public class OrdenServicioImpl implements OrdenServicio {

    private final OrdenPersistenciaPort ordenPersistencia;
    private final UsuarioPersistenciaPort usuarioPersistencia;

    public OrdenServicioImpl(OrdenPersistenciaPort ordenPersistencia,
                              UsuarioPersistenciaPort usuarioPersistencia) {
        this.ordenPersistencia = ordenPersistencia;
        this.usuarioPersistencia = usuarioPersistencia;
    }

    @Override
    public Orden crear(int idUsuario) {
        // VALIDACIÓN: el usuario debe existir
        Usuario usuario = usuarioPersistencia.buscarPorId(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + idUsuario));

        // Toda orden nueva empieza en estado PENDIENTE y con la fecha actual
        Orden orden = new Orden(LocalDateTime.now(), EstadoOrden.PENDIENTE, 0.0, usuario);
        return ordenPersistencia.guardar(orden);
    }

    @Override
    public Optional<Orden> buscarPorId(int id) {
        return ordenPersistencia.buscarPorId(id);
    }

    @Override
    public List<Orden> buscarPorUsuario(int idUsuario) {
        return ordenPersistencia.buscarPorUsuario(idUsuario);
    }

    @Override
    public List<Orden> obtenerTodos() {
        return ordenPersistencia.obtenerTodos();
    }

    @Override
    public Orden cambiarEstado(int idOrden, String nuevoEstado) {
        Orden orden = ordenPersistencia.buscarPorId(idOrden)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con id: " + idOrden));

        // Convertimos String al enum (validación de tipo: si el string no existe, lanza error)
        EstadoOrden estado = EstadoOrden.valueOf(nuevoEstado.toUpperCase());
        orden.setEstado(estado);
        return ordenPersistencia.actualizar(orden);
    }

    @Override
    public void eliminar(int id) {
        ordenPersistencia.eliminar(id);
    }
}
