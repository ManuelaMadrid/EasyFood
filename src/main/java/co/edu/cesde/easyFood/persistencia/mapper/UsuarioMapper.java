package co.edu.cesde.easyFood.persistencia.mapper;

import co.edu.cesde.easyFood.domain.entidades.Usuario;
import co.edu.cesde.easyFood.domain.enums.Rol;
import java.sql.ResultSet;
import java.sql.SQLException;

// Mapper de Usuario: convierte una fila de la tabla usuario en un objeto usuario
public class UsuarioMapper implements FilaMapper<Usuario> {

    @Override
    public Usuario mapearFila(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario(); // Creamos un Usuario vacío

        // Llenamos cada atributo con el valor de la columna
        // Los nombres entre comillas deben coincidir con los nombres de las columnas en la BD
        usuario.setIdUsuario(rs.getInt("id_usuario")); // busca la columna id_usuario y devuelve su valor como int
        usuario.setNombre(rs.getString("nombre"));// busca la columna nombre y devuelve su valor como string
        usuario.setEmail(rs.getString("email"));
        usuario.setContrasena(rs.getString("contrasena"));
        usuario.setRol(Rol.valueOf(rs.getString("rol")));  // Convierte el String usuario al enum Rol.USUARIO

        return usuario;
    }
}
