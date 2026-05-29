package co.edu.cesde.easyFood.vista;

import co.edu.cesde.easyFood.domain.entidades.Restaurante;
import co.edu.cesde.easyFood.servicios.entrada.RestauranteServicio;
import co.edu.cesde.easyFood.utilidades.FormValidador;

import java.util.List;
import java.util.Optional;

// Vista de Restaurante
public class RestauranteVista {

    private final RestauranteServicio servicio;

    public RestauranteVista(RestauranteServicio servicio)  {
        this.servicio = servicio;
    }

    public void crear() {
        System.out.println("\n=== Crear Restaurante ===");
        String nombre = FormValidador.leerString("Nombre: ");
        String categoria = FormValidador.leerString("Categoría (ej: Hamburguesas): ");
        String descripcion = FormValidador.leerString("Descripción: ");
        double calificacion = FormValidador.leerDouble("Calificación inicial (0-5): ");

        try {
            Restaurante restaurante = servicio.crear(nombre, categoria, descripcion, calificacion);
            System.out.println("Restaurante creado: " + restaurante);
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listarTodos() {
        System.out.println("\n=== Lista de Restaurantes ===");
        List<Restaurante> restaurantes = servicio.obtenerTodos();
        if (restaurantes.isEmpty()) {
            System.out.println("No hay restaurantes registrados");
        } else {
            restaurantes.forEach(System.out::println);
        }
    }

    public void buscarPorId() {
        int id = FormValidador.leerInt("Ingrese el id del restaurante: ");
        Optional<Restaurante> restaurante = servicio.buscarPorId(id);

        if (restaurante.isPresent()) {
            Restaurante r = restaurante.get();
            System.out.println(r);
        } else {
            System.out.println("Restaurante no encontrado");
        }
    }

    public void eliminar() {
        int id = FormValidador.leerInt("Ingrese el id del restaurante a eliminar: ");
        try {
            servicio.eliminar(id);
            System.out.println("Restaurante eliminado");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
