package co.edu.cesde.easyFood.persistencia.mapper;

import co.edu.cesde.easyFood.domain.entidades.Restaurante;
import java.sql.ResultSet;
import java.sql.SQLException;

// Mapper de restaurante: convierte una fila de la tabla restaurante en un objeto restaurante
public class RestauranteMapper implements FilaMapper<Restaurante> {

    @Override
    public Restaurante mapearFila(ResultSet rs) throws SQLException {
        Restaurante restaurante = new Restaurante();
        restaurante.setIdRestaurante(rs.getInt("id_restaurante"));
        restaurante.setNombre(rs.getString("nombre"));
        restaurante.setCategoria(rs.getString("categoria"));
        restaurante.setDescripcion(rs.getString("descripcion"));
        restaurante.setCalificacion(rs.getDouble("calificacion"));
        return restaurante;
    }
}
