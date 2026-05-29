package co.edu.cesde.easyFood.vista;

import co.edu.cesde.easyFood.domain.entidades.Producto;
import co.edu.cesde.easyFood.servicios.entrada.ProductoServicio;
import co.edu.cesde.easyFood.utilidades.FormValidador;

import java.util.List;
import java.util.Optional;

// Vista de Producto
public class ProductoVista {

    private final ProductoServicio servicio;

    public ProductoVista(ProductoServicio servicio) {
        this.servicio = servicio;
    }

    public void crear() {
        System.out.println("\n=== Crear Producto ===");
        String nombre = FormValidador.leerString("Nombre del producto: ");
        String descripcion = FormValidador.leerString("Descripción: ");
        double precio = FormValidador.leerDouble("Precio: ");
        String imagenUrl = FormValidador.leerString("URL de imagen (puede ser cualquier texto): ");
        boolean disponible = FormValidador.leerBoolean("¿Disponible?");
        int idRestaurante = FormValidador.leerInt("Id del restaurante al que pertenece: ");

        try {
            Producto producto = servicio.crear(nombre, descripcion, precio, imagenUrl, disponible, idRestaurante);
            System.out.println("Producto creado: " + producto);
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listarTodos() {
        System.out.println("\n=== Lista de Productos ===");
        List<Producto> productos = servicio.obtenerTodos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos");
        } else {
            productos.forEach(System.out::println);
        }
    }

    // Ver el menú de un restaurante específico
    public void verMenuDeRestaurante() {
        int idRestaurante = FormValidador.leerInt("Id del restaurante: ");
        List<Producto> productos = servicio.buscarPorRestaurante(idRestaurante);
        if (productos.isEmpty()) {
            System.out.println("Este restaurante no tiene productos");
        } else {
            System.out.println("\n=== Menú del Restaurante ===");
            productos.forEach(System.out::println);
        }
    }

    public void buscarPorId() {
        int id = FormValidador.leerInt("Ingrese el id del producto: ");
        Optional<Producto> producto = servicio.buscarPorId(id);

        if (producto.isPresent()) {
            Producto p = producto.get();
            System.out.println(p);
        } else {
            System.out.println("Producto no encontrado");
        }
    }

    public void eliminar() {
        int id = FormValidador.leerInt("Ingrese el id del producto a eliminar: ");
        try {
            servicio.eliminar(id);
            System.out.println("Producto eliminado");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
