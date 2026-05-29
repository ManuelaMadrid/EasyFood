package co.edu.cesde.easyFood.domain.entidades;
import co.edu.cesde.easyFood.domain.enums.Rol;

// solo se puede acceder a estos datos haciendo uso de los getters y setters
public class Usuario {

    // Encapsulamiento
    private int idUsuario;
    private String nombre;
    private String email;
    private String contrasena;
    private Rol rol;  // Usamos el enum Rol en vez de String para mayor seguridad

    // Constructor vacío para poder crear un objeto y luego llenar sus datos
    public Usuario() {
    }

    // Constructor con parámetros para crear un usuario con todos sus datos de una vez
    // No tiene idUsuario porque ese lo genera la base de datos (AUTO_INCREMENT)
    public Usuario(String nombre, String email, String contrasena, Rol rol) {
        this.nombre = nombre;
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    // Getters y Setters: la única forma de acceder a los atributos privados
    // Encapsulamiento: Protegemos los datos y controlamos cómo se modifican

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    @Override
    public String toString() { // toString: para imprimir el objeto de forma legible en consola
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", rol=" + rol +
                '}';
    }
}