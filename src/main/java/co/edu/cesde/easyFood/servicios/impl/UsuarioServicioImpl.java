package co.edu.cesde.easyFood.servicios.impl;

import co.edu.cesde.easyFood.domain.entidades.Usuario;
import co.edu.cesde.easyFood.domain.enums.Rol;
import co.edu.cesde.easyFood.servicios.entrada.UsuarioServicio;
import co.edu.cesde.easyFood.servicios.salida.UsuarioPersistenciaPort;

import java.util.List;
import java.util.Optional;

// Implementación del servicio Usuario: aquí va la LÓGICA DE NEGOCIO
// Conecta el puerto de entrada (UsuarioServicio) con el puerto de salida (UsuarioPersistenciaPort)
// INYECCIÓN DE DEPENDENCIAS (tema 7): recibe la dependencia por constructor
public class UsuarioServicioImpl implements UsuarioServicio {

    private final UsuarioPersistenciaPort persistencia;

    public UsuarioServicioImpl(UsuarioPersistenciaPort persistencia) {
        this.persistencia = persistencia;
    }

    @Override
    public Usuario registrar(String nombre, String email, String contrasena, String rol) {
        // VALIDACIÓN DE NEGOCIO (tema 10): no permitir email duplicado
        if (persistencia.buscarPorEmail(email).isPresent()) {
            throw new RuntimeException("Ya existe un usuario con ese email");
        }

        // Convertimos el rol de String al enum (validación de tipo)
        Rol rolEnum = Rol.valueOf(rol.toUpperCase());

        // Creamos el usuario y lo guardamos
        Usuario usuario = new Usuario(nombre, email, contrasena, rolEnum);
        return persistencia.guardar(usuario);
    }

    @Override
    public Optional<Usuario> iniciarSesion(String email, String contrasena) {
        // Busca por email y valida que la contraseña coincida
        Optional<Usuario> usuarioOpt = persistencia.buscarPorEmail(email);
        if (usuarioOpt.isPresent() && usuarioOpt.get().getContrasena().equals(contrasena)) {
            return usuarioOpt;
        }
        return Optional.empty();
    }

    @Override
    public Optional<Usuario> buscarPorId(int id) {
        return persistencia.buscarPorId(id);
    }

    @Override
    public List<Usuario> obtenerTodos() {
        return persistencia.obtenerTodos();
    }

    @Override
    public Usuario actualizar(int id, String nombre, String email, String contrasena) {
        Usuario usuario = persistencia.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));

        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setContrasena(contrasena);
        return persistencia.actualizar(usuario);
    }

    @Override
    public void eliminar(int id) {
        persistencia.eliminar(id);
    }
}
