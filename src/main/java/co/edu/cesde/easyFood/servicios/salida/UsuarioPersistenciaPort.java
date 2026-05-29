package co.edu.cesde.easyFood.servicios.salida;

import co.edu.cesde.easyFood.domain.entidades.Usuario;
import java.util.List;
import java.util.Optional;

// Puerto de salida: define qué operaciones necesitamos de la base de datos para Usuario
// Es una interfaz (contrato): dice qué hacer, pero no dice cómo
// Quien implemente esta interfaz (el adaptador MySQL) debe cumplir con todos estos métodos
public interface UsuarioPersistenciaPort {

    Usuario guardar(Usuario usuario); // Guardar un usuario nuevo en la base de datos
    Optional<Usuario> buscarPorId(int id); // Buscar un usuario por su id. Optional significa que puede no encontrarlo
    Optional<Usuario> buscarPorEmail(String email); // Buscar un usuario por su email (para login)
    List<Usuario> obtenerTodos(); // Obtener todos los usuarios
    Usuario actualizar(Usuario usuario); // Actualizar los datos de un usuario existente
    void eliminar(int id); // Eliminar un usuario por su id
}
