/**
 * 
 */
package curso.java.tienda.model.dao;

import java.util.ArrayList;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import curso.java.tienda.hibernate.HibernateManager;
import curso.java.tienda.model.MetodoPagoVO;

/**
 * @author LauraE.
 *
 */
public class MetodosPagoDAO {

	/**
	 * SACAR TODOS LOS MÉTODOS DE PAGO
	 * @return
	 */
	public static ArrayList<MetodoPagoVO> sacarMetodosPago() {
		Session session = HibernateManager.getSessionFactory().openSession();
		ArrayList<MetodoPagoVO> objs = null;
		try {
			objs = (ArrayList<MetodoPagoVO>)session.createQuery("FROM MetodoPagoVO").list();
		} catch (HibernateException e) {
			e.printStackTrace();
			session.getTransaction().rollback();
		}
		return objs;
	}

}
