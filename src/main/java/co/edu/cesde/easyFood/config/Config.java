package co.edu.cesde.easyFood.config;

import co.edu.cesde.easyFood.interfazusuario.MenuApp;
import co.edu.cesde.easyFood.persistencia.basedatos.ConexionBaseDatos;
import co.edu.cesde.easyFood.persistencia.mapper.*;
import co.edu.cesde.easyFood.persistencia.repositorio.*;
import co.edu.cesde.easyFood.servicios.entrada.*;
import co.edu.cesde.easyFood.servicios.impl.*;
import co.edu.cesde.easyFood.servicios.salida.*;
import co.edu.cesde.easyFood.vista.*;

import java.sql.Connection;

// Patrón factory: clase encargada de crear todos los objetos de la app
// Centraliza la creación en un solo lugar para que el main quede limpio
// Si queremos cambiar una implementación solo cambiamos esta clase, no tocamos el resto del código
// Inyección de dependencias porque las pasamos por el constructor
public class Config {

    // Método que crea y conecta todos los objetos, y devuelve el menuapp listo para usar
    public static MenuApp crearMenuApp() {

        // Conexión a las BD con singleton
        // Obtenemos la única conexión que existirá en toda la app
        Connection conexion = ConexionBaseDatos.getInstancia().getConexion();

        // Mappers: convierten filas de MySQL a objetos Java
        UsuarioMapper usuarioMapper = new UsuarioMapper();
        RestauranteMapper restauranteMapper = new RestauranteMapper();
        ProductoMapper productoMapper = new ProductoMapper();
        OrdenMapper ordenMapper = new OrdenMapper();

        // Repositorios: adaptadores de salida que ejecutan SQL
        // Recibimos los puertos (interfaces) y los implementamos con la versión MySQL
        UsuarioPersistenciaPort usuarioRepo = new UsuarioRepositorioMySql(conexion, usuarioMapper);
        RestaurantePersistenciaPort restauranteRepo = new RestauranteRepositorioMySql(conexion, restauranteMapper);
        ProductoPersistenciaPort productoRepo = new ProductoRepositorioMySql(conexion, productoMapper);
        OrdenPersistenciaPort ordenRepo = new OrdenRepositorioMySql(conexion, ordenMapper);

        // Servicios: lógica de negocio
        // Reciben los repositorios por constructor (inyección de dependencias)
        UsuarioServicio usuarioServicio = new UsuarioServicioImpl(usuarioRepo);
        RestauranteServicio restauranteServicio = new RestauranteServicioImpl(restauranteRepo);
        ProductoServicio productoServicio = new ProductoServicioImpl(productoRepo, restauranteRepo);
        OrdenServicio ordenServicio = new OrdenServicioImpl(ordenRepo, usuarioRepo);

        // Vistas: formularios por consola
        // Reciben los servicios por constructor
        UsuarioVista usuarioVista = new UsuarioVista(usuarioServicio);
        RestauranteVista restauranteVista = new RestauranteVista(restauranteServicio);
        ProductoVista productoVista = new ProductoVista(productoServicio);
        OrdenVista ordenVista = new OrdenVista(ordenServicio);

        // 6. Menu principal: la interfaz de usuario
        // Recibe todas las vistas
        return new MenuApp(usuarioVista, restauranteVista, productoVista, ordenVista);
    }
}
