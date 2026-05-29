package co.edu.cesde.easyFood.interfazusuario;

import co.edu.cesde.easyFood.utilidades.FormValidador;
import co.edu.cesde.easyFood.vista.OrdenVista;
import co.edu.cesde.easyFood.vista.ProductoVista;
import co.edu.cesde.easyFood.vista.RestauranteVista;
import co.edu.cesde.easyFood.vista.UsuarioVista;

// MenuApp: la interfaz de usuario principal de EasyFood
// Muestra los menús por consola y delega las acciones a las vistas
// Inyección de dependencias: recibe todas las vistas por constructor
public class MenuApp {

    private final UsuarioVista usuarioVista;
    private final RestauranteVista restauranteVista;
    private final ProductoVista productoVista;
    private final OrdenVista ordenVista;

    public MenuApp(UsuarioVista usuarioVista,
                   RestauranteVista restauranteVista,
                   ProductoVista productoVista,
                   OrdenVista ordenVista) {
        this.usuarioVista = usuarioVista;
        this.restauranteVista = restauranteVista;
        this.productoVista = productoVista;
        this.ordenVista = ordenVista;
    }

    // Método principal que arranca la aplicación
    public void iniciar() {
        System.out.println("BIENVENIDO A EASYFOOD");
        boolean continuar = true;
        while (continuar) {
            mostrarMenuPrincipal();
            int opcion = FormValidador.leerInt("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    usuarioVista.registrar();
                    break;
                case 2:
                    usuarioVista.iniciarSesion();
                    break;
                case 3:
                    menuRestaurantes();
                    break;
                case 4:
                    menuProductos();
                    break;
                case 5:
                    menuOrdenes();
                    break;
                case 6:
                    menuUsuarios();
                    break;
                case 0:
                    System.out.println("Gracias por usar EasyFood. ¡Hasta pronto!");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    // Muestra las opciones del menú principal
    private void mostrarMenuPrincipal() {
        System.out.println("\n--- Menú Principal ---");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Iniciar sesión");
        System.out.println("3. Gestionar restaurantes");
        System.out.println("4. Gestionar productos");
        System.out.println("5. Gestionar pedidos");
        System.out.println("6. Gestionar usuarios");
        System.out.println("0. Salir");
    }

    // Submenú de restaurantes
    private void menuRestaurantes() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- Menú Restaurantes ---");
            System.out.println("1. Crear restaurante");
            System.out.println("2. Ver todos los restaurantes");
            System.out.println("3. Buscar restaurante por id");
            System.out.println("4. Eliminar restaurante");
            System.out.println("0. Volver");
            int opcion = FormValidador.leerInt("Opción: ");

            switch (opcion) {
                case 1:
                    restauranteVista.crear();
                    break;
                case 2:
                    restauranteVista.listarTodos();
                    break;
                case 3:
                    restauranteVista.buscarPorId();
                    break;
                case 4:
                    restauranteVista.eliminar();
                    break;
                case 0:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    // Submenú de productos
    private void menuProductos() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- Menú Productos ---");
            System.out.println("1. Crear producto");
            System.out.println("2. Ver todos los productos");
            System.out.println("3. Ver menú de un restaurante");
            System.out.println("4. Buscar producto por id");
            System.out.println("5. Eliminar producto");
            System.out.println("0. Volver");
            int opcion = FormValidador.leerInt("Opción: ");

            switch (opcion) {
                case 1:
                    productoVista.crear();
                    break;
                case 2:
                    productoVista.listarTodos();
                    break;
                case 3:
                    productoVista.verMenuDeRestaurante();
                    break;
                case 4:
                    productoVista.buscarPorId();
                    break;
                case 5:
                    productoVista.eliminar();
                    break;
                case 0:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    // Submenú de órdenes/pedidos
    private void menuOrdenes() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- Menú Pedidos ---");
            System.out.println("1. Crear pedido");
            System.out.println("2. Ver todos los pedidos");
            System.out.println("3. Historial de pedidos de un usuario");
            System.out.println("4. Buscar pedido por id");
            System.out.println("5. Cambiar estado de un pedido");
            System.out.println("0. Volver");
            int opcion = FormValidador.leerInt("Opción: ");

            switch (opcion) {
                case 1:
                    ordenVista.crear();
                    break;
                case 2:
                    ordenVista.listarTodos();
                    break;
                case 3:
                    ordenVista.historialDeUsuario();
                    break;
                case 4:
                    ordenVista.buscarPorId();
                    break;
                case 5:
                    ordenVista.cambiarEstado();
                    break;
                case 0:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    // Submenú de usuarios (solo admin)
    private void menuUsuarios() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- Menú Usuarios ---");
            System.out.println("1. Ver todos los usuarios");
            System.out.println("2. Buscar usuario por id");
            System.out.println("3. Eliminar usuario");
            System.out.println("0. Volver");
            int opcion = FormValidador.leerInt("Opción: ");

            switch (opcion) {
                case 1:
                    usuarioVista.listarTodos();
                    break;
                case 2:
                    usuarioVista.buscarPorId();
                    break;
                case 3:
                    usuarioVista.eliminar();
                    break;
                case 0:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }
}
