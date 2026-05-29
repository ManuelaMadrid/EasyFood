package co.edu.cesde.easyFood.persistencia.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

// Interfaz genérica para mapear filas de la base de datos a objetos Java
// El <T> significa que es generica: puede convertir a cualquier tipo de objeto
// DRY: no repetimos código, una interfaz sirve para todos
public interface FilaMapper<T> {

    // Recibe un ResultSet (la fila de MySQL en la BD) y devuelve un objeto Java
    T mapearFila(ResultSet rs) throws SQLException;
}
