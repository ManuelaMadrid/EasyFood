package co.edu.cesde.easyFood.servicios.impl;

import co.edu.cesde.easyFood.domain.entidades.Producto;
import co.edu.cesde.easyFood.domain.entidades.Restaurante;
import co.edu.cesde.easyFood.servicios.entrada.ProductoServicio;
import co.edu.cesde.easyFood.servicios.salida.ProductoPersistenciaPort;
import co.edu.cesde.easyFood.servicios.salida.RestaurantePersistenciaPort;

import java.util.List;
import java.util.Optional;

// Implementación del servicio Producto
// Este servicio necesita DOS puertos de salida: ProductoPersistencia y RestaurantePersistencia
// Porque para crear un producto, debe verificar que el restaurante existe
public class ProductoServicioImpl implements ProductoServicio {

    private final ProductoPersistenciaPort productoPersistencia;
    private final RestaurantePersistenciaPort restaurantePersistencia;

    public ProductoServicioImpl(ProductoPersistenciaPort productoPersistencia,
                                 RestaurantePersistenciaPort restaurantePersistencia) {
        this.productoPersistencia = productoPersistencia;
        this.restaurantePersistencia = restaurantePersistencia;
    }

    @Override
    public Producto crear(String nombre, String descripcion, double precio, String imagenUrl, boolean disponible, int idRestaurante) {
        // VALIDACIÓN DE NEGOCIO: el restaurante debe existir antes de crear el producto
        Restaurante restaurante = restaurantePersistencia.buscarPorId(idRestaurante)
                .orElseThrow(() -> new RuntimeException("Restaurante no encontrado con id: " + idRestaurante));

        // VALIDACIÓN DE NEGOCIO: el precio no puede ser negativo
        if (precio < 0) {
            throw new RuntimeException("El precio no puede ser negativo");
        }

        Producto producto = new Producto(nombre, descripcion, precio, imagenUrl, disponible, restaurante);
        return productoPersistencia.guardar(producto);
    }

    @Override
    public Optional<Producto> buscarPorId(int id) {
        return productoPersistencia.buscarPorId(id);
    }

    @Override
    public List<Producto> buscarPorRestaurante(int idRestaurante) {
        return productoPersistencia.buscarPorRestaurante(idRestaurante);
    }

    @Override
    public List<Producto> obtenerTodos() {
        return productoPersistencia.obtenerTodos();
    }

    @Override
    public Producto actualizar(int id, String nombre, String descripcion, double precio, String imagenUrl, boolean disponible, int idRestaurante) {
        Producto producto = productoPersistencia.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));

        Restaurante restaurante = restaurantePersistencia.buscarPorId(idRestaurante)
                .orElseThrow(() -> new RuntimeException("Restaurante no encontrado"));

        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setImagenUrl(imagenUrl);
        producto.setDisponible(disponible);
        producto.setRestaurante(restaurante);
        return productoPersistencia.actualizar(producto);
    }

    @Override
    public void eliminar(int id) {
        productoPersistencia.eliminar(id);
    }
}
