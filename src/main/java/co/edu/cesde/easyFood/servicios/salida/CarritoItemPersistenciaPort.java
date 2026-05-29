package co.edu.cesde.easyFood.servicios.salida;

import co.edu.cesde.easyFood.domain.entidades.CarritoItem;
import java.util.List;

// Puerto de salido: Define qué operaciones necesitamos de la base de datos para CarritoItem
public interface CarritoItemPersistenciaPort {

    CarritoItem guardar(CarritoItem carritoItem);

    List<CarritoItem> buscarPorCarrito(int idCarrito); // Buscar todos los items de un carrito

    void eliminar(int id);
}
