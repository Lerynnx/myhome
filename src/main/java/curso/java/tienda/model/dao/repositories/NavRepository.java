/**
 * 
 */
package curso.java.tienda.model.dao.repositories;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import curso.java.tienda.model.OpcionesNavVO;


/**
 * @author LauraE.
 *
 */
@Repository
public interface NavRepository extends JpaRepository<OpcionesNavVO, Integer>  {

	@Query(value = "SELECT * FROM opciones_menu WHERE id_rol= ?1", nativeQuery = true)
	public ArrayList<OpcionesNavVO> getOpNav(int id);

}
