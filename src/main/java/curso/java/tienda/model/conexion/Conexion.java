/**
 * 
 */
package curso.java.tienda.model.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.apache.log4j.Logger;

import curso.java.tienda.servicio.Config;


/**
 * @author LauraE.
 *
 */
public class Conexion {

	private static Logger log = Logger.getLogger(Conexion.class);
	
	static String url = "jdbc:mysql://";
	static Connection conexion;
        
    public static Connection getConexion() {
	    if (conexion == null) {
	    	crearConexion();
	    }
	    return conexion;
    }
    
    public static boolean crearConexion() {
    	try {
	    	//NUEVO DRIVER UTILIZADO, DRIVER OLD com.mysql.jdbc.Driver
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        conexion = DriverManager.getConnection(url + Config.getParametro("host") + "/"+ Config.getParametro("bd"), Config.getParametro("login"), Config.getParametro("password"));

            conexion.setAutoCommit(false);
            log.info("conectado a bd");
	    } catch (SQLException e) {
	    	log.fatal("SQLException al conectar a bd");
	    	return false;
	    }
	    catch (Exception e) {
	    	log.fatal("Excepcion al conectar a bd");
	    	return false;
	    }
	    return true;
    }

    public static void desconectar(){
		try {
            conexion.close();
            conexion = null;
            log.info("desconectado de bd");
    	} catch (SQLException e) {
    		log.fatal("Excepcion al desconectar");
        }
    }
}
