package cr.ac.ucenfotec;

import java.sql.SQLException;


// CONCEPTO: JDBC (Java Database Connectivity)
// DEFINICIÓN: API estándar de Java para conectar y ejecutar consultas en bases de datos relacionales
// CÓMO SE APLICA AQUÍ: Se usa JDBC para conectar con SQL Server y ejecutar operaciones CRUD
// DETALLE DEL CÓDIGO: Todas las clases de este paquete (Connection, Statement, etc.) son parte de JDBC


/**
 * Clase responsable de crear y reutilizar la conexión a la base de datos.
 * Implementa un patrón tipo Singleton simple para AccesoBD.
 */
// CONCEPTO: Singleton (patrón de diseño)
// DEFINICIÓN: Garantiza que una clase tenga solo una instancia y proporciona un punto de acceso global
// CÓMO SE APLICA AQUÍ: Conector mantiene una única instancia estática de AccesoBD que se reutiliza
// DETALLE DEL CÓDIGO: Si accesoBD ya existe, se devuelve la misma; si es null, se crea una nueva
public class Conector {


    // CONCEPTO: Variable estática
    // DEFINICIÓN: Variable que pertenece a la clase, no a las instancias; es compartida por todos los objetos
    // CÓMO SE APLICA AQUÍ: accesoBD es compartida globalmente para tener una única conexión
    // DETALLE DEL CÓDIGO: Guarda la única instancia de AccesoBD que usará todo el sistema
    // Instancia única de acceso a base de datos
    private static AccesoBD accesoBD;


    /**
     * Retorna una instancia de AccesoBD usando driver + URL completa
     */
    // CONCEPTO: Método estático
    // DEFINICIÓN: Método que se puede llamar sin crear un objeto de la clase
    // CÓMO SE APLICA AQUÍ: Se llama con Conector.getAccesoBD() directamente
    // DETALLE DEL CÓDIGO: Es un punto de acceso público para obtener la conexión
    // CONCEPTO: Singleton con lazy initialization
    // DEFINICIÓN: La instancia única se crea solo cuando se necesita por primera vez
    // CÓMO SE APLICA AQUÍ: accesoBD se crea solo la primera vez que se llama a getAccesoBD
    // DETALLE DEL CÓDIGO: El if verifica si es null antes de crear
    public static AccesoBD getAccesoBD(String driver, String url)
            throws ClassNotFoundException, SQLException {

        if (accesoBD == null) {
            accesoBD = new AccesoBD(driver, url);
        }

        return accesoBD;
    }
    /**
     * Sobrecarga alternativa (si quieres usar usuario y contraseña separados)
     */
    // CONCEPTO: Sobrecarga de métodos (Overloading)
    // DEFINICIÓN: Varios métodos con el mismo nombre pero diferente lista de parámetros
    // CÓMO SE APLICA AQUÍ: Dos métodos getAccesoBD: uno con 2 parámetros, otro con 4
    // DETALLE DEL CÓDIGO: Java decide cuál llamar según cuántos argumentos recibe
    public static AccesoBD getAccesoBD(String driver, String url, String user, String password)
            throws ClassNotFoundException, SQLException {

        if (accesoBD == null) {
            accesoBD = new AccesoBD(driver, url, user, password);
        }
        return accesoBD;
    }


    /**
     * Permite cerrar la conexión global (buena práctica)
     */
    // CONCEPTO: Limpieza de recursos estáticos
    // DEFINICIÓN: Restablecer la instancia singleton a null para forzar recreación
    // CÓMO SE APLICA AQUÍ: Se usa al cerrar la aplicación para liberar la conexión
    // DETALLE DEL CÓDIGO: La próxima vez que se llame a getAccesoBD, se creará una nueva conexión
    public static void cerrarConexion() {
        accesoBD = null;
    }
}




