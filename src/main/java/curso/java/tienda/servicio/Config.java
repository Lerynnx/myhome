/**
 *
 */
package curso.java.tienda.servicio;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * @author LauraE.
 *
 */
public class Config {
	
	private static Properties properties = null;
        
	/**
	 * CONSTRUCTOR DE CONFIGURACIÓN QUE CARGA EL FICHERO DE PROPIEDADES PASADO POR PARÁMETRO
	 * @param fichero
	 */
    private Config(String fichero) {
        properties = new Properties();
        try {
        	properties.load(new FileInputStream(fichero));
        } catch (IOException e) {
        	e.printStackTrace();
        }
    }
 
    /**
     * CARGAR FICHERO DE PROPIEDADES
     * @param fichero
     * @return
     */
    public static Config getInstance(String fichero) {
        return new Config(fichero);
    }

    /**
     * OBTENER VALOR DE LA CLAVE PASADA POR PARÁMETRO
     * @param parametro
     * @return
     */
	public static String getParametro(String parametro) {
		String param = properties.getProperty(parametro);
		
		return param;
	}
	
	/**
	 * ACTUALIZAR EL VALOR (PASADO POR PARÁMETRO) CORRESPONDIENTE A UNA CLAVE DEL FICHERO DE PROPIEDADES
	 * @param parametro
	 * @param value
	 */
	public static void setParametro(String parametro, String value) {
		properties.setProperty(parametro, value);
	}
}
