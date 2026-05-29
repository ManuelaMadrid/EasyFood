package co.edu.cesde.easyFood.servicios.entrada;

import co.edu.cesde.easyFood.domain.entidades.Usuario;
import java.util.List;
import java.util.Optional;

// Puerto de entrada: define qué acciones puede realizar el sistema con usuarios
// La vista (menú) usa esta interfaz para comunicarse con la lógica de negocio
// Es como el "menú de opciones" que tiene el usuario disponible
public interface UsuarioServicio {

    // Registrar un nuevo usuario
    Usuario registrar(String nombre, String email, String contrasena, String rol);

    // Iniciar sesión con email y contraseña
    Optional<Usuario> iniciarSesion(String email, String contrasena);

    // Buscar un usuario por id
    Optional<Usuario> buscarPorId(int id);

    // Obtener todos los usuarios (solo para admin)
    List<Usuario> obtenerTodos();

    // Actualizar datos de un usuario
    Usuario actualizar(int id, String nombre, String email, String contrasena);

    // Eliminar un usuario
    void eliminar(int id);
}
