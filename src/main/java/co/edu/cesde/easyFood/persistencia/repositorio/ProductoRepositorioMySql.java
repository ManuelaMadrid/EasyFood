package co.edu.cesde.easyFood.persistencia.repositorio;

import co.edu.cesde.easyFood.domain.entidades.Producto;
import co.edu.cesde.easyFood.persistencia.mapper.ProductoMapper;
import co.edu.cesde.easyFood.servicios.salida.ProductoPersistenciaPort;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Adaptador MySQL para Producto: implementa el puerto de salida con SQL real
public class ProductoRepositorioMySql implements ProductoPersistenciaPort {

    private final Connection conexion;
    private final ProductoMapper mapper;

    public ProductoRepositorioMySql(Connection conexion, ProductoMapper mapper) {
        this.conexion = conexion;
        this.mapper = mapper;
    }

    @Override
    public Producto guardar(Producto producto) {
        String sql = "INSERT INTO producto (nombre, descripcion, precio, imagen_url, disponible, id_restaurante) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setString(4, producto.getImagenUrl());
            ps.setBoolean(5, producto.isDisponible());
            ps.setInt(6, producto.getRestaurante().getIdRestaurante());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                producto.setIdProducto(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar producto: " + e.getMessage(), e);
        }
        return producto;
    }

    @Override
    public Optional<Producto> buscarPorId(int id) {
        String sql = "SELECT * FROM producto WHERE id_producto = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar producto: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Producto> buscarPorRestaurante(int idRestaurante) {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM producto WHERE id_restaurante = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idRestaurante);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                productos.add(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar productos por restaurante: " + e.getMessage(), e);
        }
        return productos;
    }

    @Override
    public List<Producto> obtenerTodos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM producto";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                productos.add(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener productos: " + e.getMessage(), e);
        }
        return productos;
    }

    @Override
    public Producto actualizar(Producto producto) {
        String sql = "UPDATE producto SET nombre = ?, descripcion = ?, precio = ?, imagen_url = ?, disponible = ?, id_restaurante = ? WHERE id_producto = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setString(4, producto.getImagenUrl());
            ps.setBoolean(5, producto.isDisponible());
            ps.setInt(6, producto.getRestaurante().getIdRestaurante());
            ps.setInt(7, producto.getIdProducto());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar producto: " + e.getMessage(), e);
        }
        return producto;
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar producto: " + e.getMessage(), e);
        }
    }
}
