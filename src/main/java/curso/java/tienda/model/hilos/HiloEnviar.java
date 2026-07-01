/**
 * 
 */
package curso.java.tienda.model.hilos;

import curso.java.tienda.model.dao.PedidosDAO;
import curso.java.tienda.servicio.ServicioComun;

/**
 * @author LauraE.
 *
 */
public class HiloEnviar implements Runnable {

	@Override
	public void run() {

		while(ServicioComun.bandera) {
			try {
				Thread.currentThread().sleep(60000);// UN MINUTO
				PedidosDAO.enviarPedidos();
			} catch (InterruptedException e) {
				System.out.println("Hilo parado forzosamente por la orden executor.shutdownNow");
			}
		}
	}

}
