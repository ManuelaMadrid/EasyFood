package co.edu.cesde.easyFood.persistencia.mapper;

import co.edu.cesde.easyFood.domain.entidades.Producto;
import co.edu.cesde.easyFood.domain.entidades.Restaurante;
import java.sql.ResultSet;
import java.sql.SQLException;

// Mapper de Producto: convierte una fila de la tabla producto en un objeto Producto
public class ProductoMapper implements FilaMapper<Producto> {

    @Override
    public Producto mapearFila(ResultSet rs) throws SQLException {
        Producto producto = new Producto();
        producto.setIdProducto(rs.getInt("id_producto"));
        producto.setNombre(rs.getString("nombre"));
        producto.setDescripcion(rs.getString("descripcion"));
        producto.setPrecio(rs.getDouble("precio"));
        producto.setImagenUrl(rs.getString("imagen_url"));
        producto.setDisponible(rs.getBoolean("disponible"));

        // Creamos un Restaurante con solo el id (los demás datos se pueden cargar después)
        Restaurante restaurante = new Restaurante();
        restaurante.setIdRestaurante(rs.getInt("id_restaurante"));
        producto.setRestaurante(restaurante);

        return producto;
    }
}
