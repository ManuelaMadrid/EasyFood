package co.edu.cesde.easyFood.servicios.salida;

import co.edu.cesde.easyFood.domain.entidades.OrdenItem;
import java.util.List;

// Puerto de salida: define qué operaciones necesitamos de la base de datos para OrdenItem
public interface OrdenItemPersistenciaPort {

    OrdenItem guardar(OrdenItem ordenItem);

    List<OrdenItem> buscarPorOrden(int idOrden); // Buscar todos los items de una orden específica

    void eliminar(int id);
}
