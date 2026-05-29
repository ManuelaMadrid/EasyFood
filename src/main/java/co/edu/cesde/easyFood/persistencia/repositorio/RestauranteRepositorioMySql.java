package co.edu.cesde.easyFood.persistencia.repositorio;

import co.edu.cesde.easyFood.domain.entidades.Restaurante;
import co.edu.cesde.easyFood.persistencia.mapper.RestauranteMapper;
import co.edu.cesde.easyFood.servicios.salida.RestaurantePersistenciaPort;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Adaptador MySQL para Restaurante: implementa el puerto de salida con SQL real
public class RestauranteRepositorioMySql implements RestaurantePersistenciaPort {

    private final Connection conexion;
    private final RestauranteMapper mapper;

    public RestauranteRepositorioMySql(Connection conexion, RestauranteMapper mapper) {
        this.conexion = conexion;
        this.mapper = mapper;
    }

    @Override
    public Restaurante guardar(Restaurante restaurante) {
        String sql = "INSERT INTO restaurante (nombre, categoria, descripcion, calificacion) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, restaurante.getNombre());
            ps.setString(2, restaurante.getCategoria());
            ps.setString(3, restaurante.getDescripcion());
            ps.setDouble(4, restaurante.getCalificacion());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                restaurante.setIdRestaurante(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar restaurante: " + e.getMessage(), e);
        }
        return restaurante;
    }

    @Override
    public Optional<Restaurante> buscarPorId(int id) {
        String sql = "SELECT * FROM restaurante WHERE id_restaurante = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar restaurante: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Restaurante> obtenerTodos() {
        List<Restaurante> restaurantes = new ArrayList<>();
        String sql = "SELECT * FROM restaurante";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                restaurantes.add(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener restaurantes: " + e.getMessage(), e);
        }
        return restaurantes;
    }

    @Override
    public Restaurante actualizar(Restaurante restaurante) {
        String sql = "UPDATE restaurante SET nombre = ?, categoria = ?, descripcion = ?, calificacion = ? WHERE id_restaurante = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, restaurante.getNombre());
            ps.setString(2, restaurante.getCategoria());
            ps.setString(3, restaurante.getDescripcion());
            ps.setDouble(4, restaurante.getCalificacion());
            ps.setInt(5, restaurante.getIdRestaurante());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar restaurante: " + e.getMessage(), e);
        }
        return restaurante;
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM restaurante WHERE id_restaurante = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar restaurante: " + e.getMessage(), e);
        }
    }
}
