package co.edu.cesde.easyFood.vista;

import co.edu.cesde.easyFood.domain.entidades.Usuario;
import co.edu.cesde.easyFood.servicios.entrada.UsuarioServicio;
import co.edu.cesde.easyFood.utilidades.FormValidador;

import java.util.List;
import java.util.Optional;

// Vista de Usuario: muestra los formularios por consola y llama al servicio
// La vista no sabe sql ni reglas de negocio: solo pide datos y muestra resultados
public class UsuarioVista {

    // Inyección de dependencias: recibe el servicio (interfaz, no la implementación)
    private final UsuarioServicio servicio;

    public UsuarioVista(UsuarioServicio servicio) {
        this.servicio = servicio;
    }

    // Formulario para registrar un nuevo usuario
    public void registrar() {
        System.out.println("\n=== Registrar Usuario ===");
        String nombre = FormValidador.leerString("Nombre: ");
        String email = FormValidador.leerString("Email: ");
        String contrasena = FormValidador.leerString("Contraseña: ");
        String rol = FormValidador.leerString("Rol (USUARIO/ADMIN/RESTAURANTE): ");

        try {
            Usuario usuario = servicio.registrar(nombre, email, contrasena, rol);
            System.out.println("Usuario registrado: " + usuario);
        } catch (RuntimeException e) {
            System.out.println("Error al registrar: " + e.getMessage());
        }
    }

    // Formulario para iniciar sesión, devuelve el usuario si las credenciales son correctas
    public Optional<Usuario> iniciarSesion() {
        System.out.println("\n=== Iniciar Sesión ===");
        String email = FormValidador.leerString("Email: ");
        String contrasena = FormValidador.leerString("Contraseña: ");

        Optional<Usuario> usuario = servicio.iniciarSesion(email, contrasena);
        if (usuario.isPresent()) {
            System.out.println("Bienvenido, " + usuario.get().getNombre());
        } else {
            System.out.println("Credenciales incorrectas");
        }
        return usuario;
    }

    // Mostrar todos los usuarios
    public void listarTodos() {
        System.out.println("\n=== Lista de Usuarios ===");
        List<Usuario> usuarios = servicio.obtenerTodos();
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados");
        } else {
            usuarios.forEach(System.out::println);
        }
    }

    // Buscar por id
    public void buscarPorId() {
        int id = FormValidador.leerInt("Ingrese el id del usuario: ");
        Optional<Usuario> usuario = servicio.buscarPorId(id);

        // Si el Optional tiene un usuario adentro, lo muestra. Si está vacío, avisa.
        if (usuario.isPresent()) {
            Usuario u = usuario.get();
            System.out.println(u);
        } else {
            System.out.println("Usuario no encontrado");
        }
    }

    // Eliminar usuario
    public void eliminar() {
        int id = FormValidador.leerInt("Ingrese el id del usuario a eliminar: ");
        try {
            servicio.eliminar(id);
            System.out.println("Usuario eliminado");
        } catch (RuntimeException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}
