package co.edu.cesde.easyFood.persistencia.mapper;

import co.edu.cesde.easyFood.domain.entidades.Orden;
import co.edu.cesde.easyFood.domain.entidades.Usuario;
import co.edu.cesde.easyFood.domain.enums.EstadoOrden;
import java.sql.ResultSet;
import java.sql.SQLException;

// Convierte una fila de la tabla orden en un objeto Orden
public class OrdenMapper implements FilaMapper<Orden> {

    @Override
    public Orden mapearFila(ResultSet rs) throws SQLException {
        Orden orden = new Orden();
        orden.setIdOrden(rs.getInt("id_orden"));
        orden.setFecha(rs.getTimestamp("fecha").toLocalDateTime());  // Convierte Timestamp a LocalDateTime
        orden.setEstado(EstadoOrden.valueOf(rs.getString("estado")));  // Convierte String al enum
        orden.setTotal(rs.getDouble("total"));

        Usuario usuario = new Usuario(); // Creamos un Usuario con solo el id
        usuario.setIdUsuario(rs.getInt("id_usuario"));
        orden.setUsuario(usuario);

        return orden;
    }
}
