/**
 * 
 */
package curso.java.tienda.servicio;

import javax.annotation.PreDestroy;

import org.springframework.stereotype.Component;

/**
 * @author LauraE.
 *
 */
@Component
public class BeanCierre {

	/**
	 * ESTE MÉTODO SE UTILIZARÁ PARA INCLUIR TODAS AQUELLAS ACCIONES QUE QUERAMOS EJECUTAR EN EL CIERRE
	 */
	@PreDestroy
	public void destroy() {
		//PARAMOS EL HILO
		ServicioComun.pararHilo();
	}

}
