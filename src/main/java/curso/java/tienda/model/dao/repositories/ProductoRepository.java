/**
 * 
 */
package curso.java.tienda.model.dao.repositories;

import java.util.Date;
import java.util.LinkedList;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import curso.java.tienda.model.ProductoVO;

/**
 * @author LauraE.
 *
 */
@Repository
public interface ProductoRepository extends JpaRepository<ProductoVO, Integer>  {

	@Transactional
	@Modifying
	@Query(value = "UPDATE productos SET stock=?1 WHERE id=?2 ", nativeQuery = true)
	public int actualizarStockProducto(int stock, int id);

	@Transactional
	@Modifying
	@Query(value = "UPDATE productos SET baja=?1 WHERE id=?2 ", nativeQuery = true)
	public int cambiarBajaProducto(boolean baja, int id);

	@Query(value = "select * from productos where precio < ?1 AND baja=0  limit ?2, ?3 ", nativeQuery = true)
	public LinkedList<ProductoVO> getProductosLimitados(double precioM, int start, int total);//start-1

	@Query(value = "select * from productos where id_categoria=?1 AND baja=0 AND precio < ?2  limit ?3, ?4 ", nativeQuery = true)
	public LinkedList<ProductoVO> getProductosLimitadosFiltrados(int id_rol, double precioM, int start, int total);//start-1

	@Query(value = "select * from productos where nombre LIKE %?1% AND baja=0 AND precio < ?2 limit ?3, ?4 ", nativeQuery = true)
	public LinkedList<ProductoVO> getProductosLimitadosPalabraClave(String nombre, double precioM, int start, int total);//start-1

	@Query(value = "select count(id) from productos where precio < :pmax AND baja=0", nativeQuery = true)
	public int getNumberProductos(double pmax);

	@Query(value = "select count(id) from productos where id_categoria=?1 AND baja=0 AND precio < ?2 ", nativeQuery = true)
	public int getNumberProductosFiltrados(int id_categoria, double precioM);

	@Query(value = "select count(id) from productos where nombre LIKE %?1% AND baja=0 AND precio < ?2 ", nativeQuery = true)
	public int getNumberProductosPalabraClave(String nombre, double precioM);

	@Transactional
	@Modifying
	@Query(value = "UPDATE productos SET imagen=? WHERE id=? ", nativeQuery = true)
	public int actualizarImagenProducto(String img, int id);

	@Transactional
	@Modifying
	@Query(value = "UPDATE productos SET id_categoria=?1, nombre=?2, descripcion=?3, precio=?4, stock=?5, impuesto=?6  WHERE id=?7 ", nativeQuery = true)
	public int actualizarProducto(int id_categoria, String nombre, String descripcion, double precio, int stock, float impuesto, int id);
//
//	@Transactional
//	@Modifying
//	@Query(value = "INSERT INTO `productos` (`id_categoria`, `nombre`, `descripcion`, `precio`, `stock`, `fecha_baja`, `impuesto`) VALUES (?1,?2,?3,?4,?5,?6,?7)", nativeQuery = true)
//	public int insertarProducto(int id_categoria,String nombre,String descripcion,double precio,int stock,Date fecha_baja,float impuesto);

	@Transactional
	@Modifying
	@Query(value = "INSERT INTO `productos` (`id_categoria`, `nombre`, `descripcion`, `precio`, `stock`, `impuesto`) VALUES (?1,?2,?3,?4,?5,?6)", nativeQuery = true)
	public int insertarProductos(int id_categoria,String nombre,String descripcion,double precio,int stock,float impuesto);

}
