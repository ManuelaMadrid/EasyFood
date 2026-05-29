# EasyFood

Plataforma de pedidos de comida rápida para zonas universitarias de Medellín.
Backend en **Java 21** con **arquitectura hexagonal** (Puertos y Adaptadores),
acceso a datos con **JDBC puro** y base de datos **MySQL**.

> Proyecto académico · CESDE · Backend 2026

## Equipo

- Matías Sepúlveda Santiago
- Andrés Felipe Serna
- George Smith Días
- Manuela Madrid Vasco

## Stack

| Componente | Tecnología |
|------------|------------|
| Lenguaje   | Java 21+   |
| Build      | Maven      |
| Base de datos | MySQL 9 |
| Acceso a datos | JDBC (sin Spring) |
| Interfaz   | Consola (Scanner) |
| IDE recomendado | IntelliJ IDEA |

## Arquitectura

El proyecto sigue el patrón **Puertos y Adaptadores**:

- **Dominio** en el centro (entidades, enums, validaciones).
- **Puertos de entrada** (interfaces que el sistema expone).
- **Puertos de salida** (interfaces que el sistema necesita).
- **Adaptadores** concretos: Vistas (entrada) y Repositorios MySQL (salida).

## Estructura del proyecto

```
src/main/java/co/edu/cesde/easyFood/
  Main.java
  config/                  -> Patrón Factory (Config.java)
  domain/
    entidades/             -> 7 entidades del dominio
    enums/                 -> Rol, EstadoOrden
  servicios/
    entrada/               -> Puertos de entrada (interfaces)
    salida/                -> Puertos de salida (interfaces)
    impl/                  -> Lógica de negocio
  persistencia/
    basedatos/             -> Conexión Singleton
    mapper/                -> ResultSet → Objeto
    repositorio/           -> DAOs MySQL (adaptadores)
  vista/                   -> Formularios por consola
  interfazusuario/         -> Menú principal
  utilidades/              -> FormValidador
```

## Cómo ejecutar

### Pre-requisitos
- Java 21 o superior
- MySQL Server corriendo en `localhost:3306`
- IntelliJ IDEA (recomendado)

### Pasos
1. Iniciar MySQL.

   ```bash
   # macOS
   sudo /usr/local/mysql/support-files/mysql.server start
   ```

2. Crear la base de datos importando el script:

   ```bash
   /usr/local/mysql/bin/mysql -u root -p < docs/easyfood.sql
   ```

3. Abrir el proyecto en IntelliJ como **proyecto Maven**.
4. Ajustar la contraseña en
   `src/main/java/co/edu/cesde/easyFood/persistencia/basedatos/ConexionBaseDatos.java`.
5. Ejecutar `Main.java`.

## Los 11 temas aplicados

| # | Tema | Dónde se aplica |
|---|------|-----------------|
| 1 | POO (4 pilares) | Entidades y servicios |
| 2 | SOLID, DRY, KISS | Estructura completa |
| 3 | Arquitectura hexagonal | Puertos y adaptadores |
| 4 | JDBC y DAO | `persistencia/repositorio/` |
| 5 | Patrón Factory | `config/Config.java` |
| 6 | Patrón Singleton | `ConexionBaseDatos.java` |
| 7 | Inyección de Dependencias | Todos los constructores |
| 8 | Excepciones | Repositorios y FormValidador |
| 9 | Relaciones entre clases | Entidades del dominio |
| 10 | Validaciones | FormValidador y servicios |
| 11 | Colecciones | List, Optional, Enum |

## Base de datos

El script completo está en `docs/easyfood.sql` (esquema + datos de prueba).

Las 8 tablas son: `usuario`, `restaurante`, `producto`, `orden`, `orden_item`,
`carrito`, `carrito_item`.

## Documentación

La documentación técnica completa y la presentación están en formato PDF
fuera del repositorio (entregables del proyecto).
