package co.edu.cesde.easyFood;

import co.edu.cesde.easyFood.config.Config;
import co.edu.cesde.easyFood.interfazusuario.MenuApp;

// Clase principal: punto de entrada de la aplicación EasyFood
// Aquí inicia el programa
public class Main {

    public static void main(String[] args) {
        // El Config se encarga de crear y conectar TODOS los objetos
        // Devuelve el menú principal listo para usar
        MenuApp menuApp = Config.crearMenuApp();

        // Arrancamos la aplicación
        menuApp.iniciar();
    }
}
