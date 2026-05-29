package co.edu.cesde.easyFood.persistencia.repositorio;

import co.edu.cesde.easyFood.domain.entidades.Orden;
import co.edu.cesde.easyFood.persistencia.mapper.OrdenMapper;
import co.edu.cesde.easyFood.servicios.salida.OrdenPersistenciaPort;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Adaptador MySQL para Orden: implementa el puerto de salida con SQL real
public class OrdenRepositorioMySql implements OrdenPersistenciaPort {

    private final Connection conexion;
    private final OrdenMapper mapper;

    public OrdenRepositorioMySql(Connection conexion, OrdenMapper mapper) {
        this.conexion = conexion;
        this.mapper = mapper;
    }

    @Override
    public Orden guardar(Orden orden) {
        String sql = "INSERT INTO orden (fecha, estado, total, id_usuario) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setTimestamp(1, Timestamp.valueOf(orden.getFecha()));  // Convierte LocalDateTime a Timestamp
            ps.setString(2, orden.getEstado().name());                // Convierte enum a String
            ps.setDouble(3, orden.getTotal());
            ps.setInt(4, orden.getUsuario().getIdUsuario());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                orden.setIdOrden(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar orden: " + e.getMessage(), e);
        }
        return orden;
    }

    @Override
    public Optional<Orden> buscarPorId(int id) {
        String sql = "SELECT * FROM orden WHERE id_orden = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar orden: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Orden> buscarPorUsuario(int idUsuario) {
        List<Orden> ordenes = new ArrayList<>();
        String sql = "SELECT * FROM orden WHERE id_usuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ordenes.add(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar ordenes por usuario: " + e.getMessage(), e);
        }
        return ordenes;
    }

    @Override
    public List<Orden> obtenerTodos() {
        List<Orden> ordenes = new ArrayList<>();
        String sql = "SELECT * FROM orden";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ordenes.add(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener ordenes: " + e.getMessage(), e);
        }
        return ordenes;
    }

    @Override
    public Orden actualizar(Orden orden) {
        String sql = "UPDATE orden SET fecha = ?, estado = ?, total = ?, id_usuario = ? WHERE id_orden = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(orden.getFecha()));
            ps.setString(2, orden.getEstado().name());
            ps.setDouble(3, orden.getTotal());
            ps.setInt(4, orden.getUsuario().getIdUsuario());
            ps.setInt(5, orden.getIdOrden());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar orden: " + e.getMessage(), e);
        }
        return orden;
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM orden WHERE id_orden = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar orden: " + e.getMessage(), e);
        }
    }
}
