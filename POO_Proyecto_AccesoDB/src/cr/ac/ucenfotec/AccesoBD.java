package cr.ac.ucenfotec;


import java.sql.*;


/**
 * Clase encargada de manejar la conexión JDBC y ejecutar queries.
 * Capa base de acceso a datos (DAO -> AccesoBD -> SQL Server)
 */
// CONCEPTO: Capa de acceso a datos (Data Access Layer)
// DEFINICIÓN: Abstracción que maneja directamente la comunicación con la base de datos
// CÓMO SE APLICA AQUÍ: AccesoBD es la capa inferior que ejecuta SQL contra SQL Server
// DETALLE DEL CÓDIGO: Esta clase envuelve Connection y Statement para simplificar las operaciones
public class AccesoBD {


    // CONCEPTO: Connection (JDBC)
    // DEFINICIÓN: Representa la sesión activa con una base de datos específica
    // CÓMO SE APLICA AQUÍ: conn guarda la conexión abierta a SQL Server
    // DETALLE DEL CÓDIGO: Todas las consultas se ejecutan usando esta conexión
    private Connection conn;

    // CONCEPTO: Statement (JDBC)
    // DEFINICIÓN: Objeto usado para ejecutar consultas SQL estáticas en la base de datos
    // CÓMO SE APLICA AQUÍ: stmt ejecuta sentencias SQL sin parámetros
    // DETALLE DEL CÓDIGO: Se crea a partir de la conexión y se usa en ejecutarQuery y ejecutarConsulta
    private Statement stmt;


    // ===============================
    // CONSTRUCTOR (STRING COMPLETO)
    // ===============================
    // CONCEPTO: Constructor con parámetros
    // DEFINICIÓN: Método especial que inicializa un objeto cuando se crea con new
    // CÓMO SE APLICA AQUÍ: Recibe driver y URL; establece la conexión a la BD
    // DETALLE DEL CÓDIGO: Cuando se crea un AccesoBD, automáticamente se conecta a la BD
    // CONCEPTO: Class.forName (carga dinámica de driver JDBC)
    // DEFINICIÓN: Método que carga una clase en memoria dinámicamente usando su nombre como String
    // CÓMO SE APLICA AQUÍ: Carga el driver de SQL Server para que JDBC pueda comunicarse con él
    // DETALLE DEL CÓDIGO: El driver debe estar en el classpath; si no, lanza ClassNotFoundException
    public AccesoBD(String driver, String strConexion)
            throws ClassNotFoundException, SQLException {


        Class.forName(driver);
        // CONCEPTO: DriverManager (JDBC)
        // DEFINICIÓN: Clase que gestiona los controladores JDBC y establece conexiones a bases de datos
        // CÓMO SE APLICA AQUÍ: getConnection crea un objeto Connection a SQL Server
        // DETALLE DEL CÓDIGO: La URL strConexion incluye servidor, BD, usuario y contraseña
        conn = DriverManager.getConnection(strConexion);
        // CONCEPTO: createStatement (JDBC)
        // DEFINICIÓN: Método de Connection que crea un objeto Statement para ejecutar SQL
        // CÓMO SE APLICA AQUÍ: Crea un Statement que se usará para las consultas
        // DETALLE DEL CÓDIGO: Statement es adecuado para consultas sin parámetros variables
        stmt = conn.createStatement();
    }


    // ===============================
    // CONSTRUCTOR (PARAMETROS SEPARADOS)
    // ===============================
    // CONCEPTO: Sobrecarga de constructor
    // DEFINICIÓN: Varios constructores con diferentes parámetros para crear objetos de distintas formas
    // CÓMO SE APLICA AQUÍ: Este constructor recibe driver, url, user y password por separado
    // DETALLE DEL CÓDIGO: DriverManager.getConnection puede recibir parámetros separados o una URL completa
    public AccesoBD(String driver, String url, String user, String password)
            throws ClassNotFoundException, SQLException {


        Class.forName(driver);
        // CONCEPTO: getConnection con credenciales separadas
        // DEFINICIÓN: DriverManager puede recibir URL, usuario y contraseña como parámetros individuales
        // CÓMO SE APLICA AQUÍ: url es solo la dirección; user y password van aparte
        // DETALLE DEL CÓDIGO: Esta forma es más legible cuando se necesita especificar usuario y contraseña
        conn = DriverManager.getConnection(url, user, password);
        stmt = conn.createStatement();
    }


    // ===============================
    // INSERT / UPDATE / DELETE
    // ===============================
    // CONCEPTO: executeUpdate (JDBC)
    // DEFINICIÓN: Método de Statement que ejecuta sentencias SQL que modifican datos (INSERT, UPDATE, DELETE)
    // CÓMO SE APLICA AQUÍ: Ejecuta cualquier query que no sea SELECT
    // DETALLE DEL CÓDIGO: Retorna el número de filas afectadas, aunque aquí no se usa el valor
    public void ejecutarQuery(String query) throws SQLException {
        stmt.executeUpdate(query);
    }


    // ===============================
    // SELECT
    // ===============================
    // CONCEPTO: executeQuery (JDBC)
    // DEFINICIÓN: Método de Statement que ejecuta consultas SELECT y devuelve un ResultSet
    // CÓMO SE APLICA AQUÍ: Ejecuta consultas que devuelven datos de la BD
    // DETALLE DEL CÓDIGO: SELECT es el único tipo de SQL que usa este método
    // CONCEPTO: ResultSet (JDBC)
    // DEFINICIÓN: Tabla de datos virtual que representa los resultados de una consulta SELECT
    // CÓMO SE APLICA AQUÍ: Guarda las filas devueltas por la consulta
    // DETALLE DEL CÓDIGO: El ResultSet se recorre con next() para acceder a cada fila
    public ResultSet ejecutarConsulta(String query) throws SQLException {
        return stmt.executeQuery(query);
    }


    // ===============================
    // CERRAR CONEXIÓN (BUENA PRÁCTICA)
    // ===============================
    // CONCEPTO: try-catch para manejo de excepciones
    // DEFINICIÓN: Bloque que captura y maneja errores sin que el programa falle
    // CÓMO SE APLICA AQUÍ: Si hay error al cerrar, se muestra un mensaje pero no se lanza excepción
    // DETALLE DEL CÓDIGO: Esto evita que un error de cierre detenga la aplicación
    // CONCEPTO: Limpieza de recursos JDBC
    // DEFINICIÓN: Cerrar conexiones y statements libera recursos del servidor de BD
    // CÓMO SE APLICA AQUÍ: Se cierran en orden inverso (stmt primero, luego conn)
    // DETALLE DEL CÓDIGO: Si algo es null, no se intenta cerrar (evita NullPointerException)
    public void cerrar() {
        try {
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            System.out.println("Error cerrando conexión: " + e.getMessage());
        }
    }
}


