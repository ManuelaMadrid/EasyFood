package co.edu.cesde.easyFood.persistencia.basedatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Patrón Singleton para que solo exista una conexión a la base de datos
public class ConexionBaseDatos {

    private static ConexionBaseDatos instancia;
    private final Connection conexion;

    // Datos para conectarse a MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/easyfood";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "TU_CONTRASENA_AQUI"; // cambiar antes de ejecutar

    private ConexionBaseDatos() {
        try {
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("Conexión exitosa a la base de datos EasyFood");
        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar a la base de datos: " + e.getMessage(), e);
        }
    }

    public static synchronized ConexionBaseDatos getInstancia() {
        // Si aún no existe la instancia, la crea. Si ya existe, devuelve la que ya está
        if (instancia == null) {
            instancia = new ConexionBaseDatos();
        }
        return instancia;
    }

    // Devuelve la conexión para que los repositorios la usen
    public Connection getConexion() {
        return conexion;
    }
}
