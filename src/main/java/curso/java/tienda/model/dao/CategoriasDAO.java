/**
 * 
 */
package curso.java.tienda.model.dao;

import java.util.ArrayList;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import curso.java.tienda.hibernate.HibernateManager;
import curso.java.tienda.model.CategoriaVO;

/**
 * @author LauraE.
 *
 */
public class CategoriasDAO {

	/**
	 * SACAR TODAS LAS CATEGORIAS
	 * @return
	 */
	public static ArrayList<CategoriaVO> sacarCategorias() {
		Session session = HibernateManager.getSessionFactory().openSession();
		ArrayList<CategoriaVO> objs = null;
		try {
			objs = (ArrayList<CategoriaVO>)session.createQuery("FROM CategoriaVO").list();
		} catch (HibernateException e) {
			e.printStackTrace();
			session.getTransaction().rollback();
		}
		return objs;
	}
}
