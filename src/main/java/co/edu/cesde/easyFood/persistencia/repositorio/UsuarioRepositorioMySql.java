package co.edu.cesde.easyFood.persistencia.repositorio;

import co.edu.cesde.easyFood.domain.entidades.Usuario;
import co.edu.cesde.easyFood.persistencia.mapper.UsuarioMapper;
import co.edu.cesde.easyFood.servicios.salida.UsuarioPersistenciaPort;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// ADAPTADOR (tema 3): esta clase IMPLEMENTA el puerto de salida UsuarioPersistenciaPort
// Es el "mesero" que sabe CÓMO hacer las tareas que la interfaz definió
// Usa JDBC (tema 4) para ejecutar SQL contra MySQL
// Usa el patrón DAO (Data Access Object): una clase dedicada a acceder a datos de una tabla
public class UsuarioRepositorioMySql implements UsuarioPersistenciaPort {

    // Dependencias que necesita este repositorio (INYECCIÓN DE DEPENDENCIAS - tema 7)
    // No las crea él mismo, se las pasan por el constructor
    private final Connection conexion;
    private final UsuarioMapper mapper;

    // Constructor: recibe la conexión y el mapper desde afuera
    // Esto es INYECCIÓN DE DEPENDENCIAS: no hace "new" aquí dentro
    public UsuarioRepositorioMySql(Connection conexion, UsuarioMapper mapper) {
        this.conexion = conexion;
        this.mapper = mapper;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        // SQL para insertar un usuario nuevo
        // Los signos ? son PARÁMETROS: se reemplazan después con valores reales
        // Esto evita SQL Injection (un ataque de seguridad)
        String sql = "INSERT INTO usuario (nombre, email, contrasena, rol) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            // Reemplazamos cada ? con el valor correspondiente
            ps.setString(1, usuario.getNombre());       // El primer ? = nombre
            ps.setString(2, usuario.getEmail());         // El segundo ? = email
            ps.setString(3, usuario.getContrasena());    // El tercer ? = contrasena
            ps.setString(4, usuario.getRol().name());    // El cuarto ? = rol (convertimos enum a String)

            // Ejecutamos el INSERT
            ps.executeUpdate();

            // Obtenemos el id que MySQL generó automáticamente (AUTO_INCREMENT)
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                usuario.setIdUsuario(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar usuario: " + e.getMessage(), e);
        }
        return usuario;
    }

    @Override
    public Optional<Usuario> buscarPorId(int id) {
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);  // El ? se reemplaza con el id que buscamos
            ResultSet rs = ps.executeQuery();  // Ejecutamos el SELECT

            if (rs.next()) {
                // Si encontró un resultado, usamos el mapper para convertirlo a objeto
                return Optional.of(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar usuario por id: " + e.getMessage(), e);
        }
        // Si no encontró nada, devuelve Optional vacío (en vez de null)
        return Optional.empty();
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        String sql = "SELECT * FROM usuario WHERE email = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar usuario por email: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Usuario> obtenerTodos() {
        // Lista donde guardaremos todos los usuarios (COLECCIONES - tema 11)
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Recorremos cada fila del resultado
            while (rs.next()) {
                // Cada fila la convertimos a un objeto Usuario con el mapper
                usuarios.add(mapper.mapearFila(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener usuarios: " + e.getMessage(), e);
        }
        return usuarios;
    }

    @Override
    public Usuario actualizar(Usuario usuario) {
        String sql = "UPDATE usuario SET nombre = ?, email = ?, contrasena = ?, rol = ? WHERE id_usuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getContrasena());
            ps.setString(4, usuario.getRol().name());
            ps.setInt(5, usuario.getIdUsuario());  // El WHERE: cuál usuario actualizar
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar usuario: " + e.getMessage(), e);
        }
        return usuario;
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar usuario: " + e.getMessage(), e);
        }
    }
}
