/**
 * 
 */
package curso.java.tienda.model.dao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import curso.java.tienda.model.CategoriaVO;


/**
 * @author LauraE.
 *
 */
@Repository
public interface CategoriasRepository extends JpaRepository<CategoriaVO, Integer>  {

}
