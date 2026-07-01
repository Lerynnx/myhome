/**
 * 
 */
package curso.java.tienda.model.dao.repositories;

import java.util.LinkedList;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import curso.java.tienda.model.DetallesPedidoVO;

/**
 * @author LauraE.
 *
 */
@Repository
public interface DetallesPedidoRepository extends JpaRepository<DetallesPedidoVO, Integer>  {

	@Transactional
	@Modifying
	@Query(value = "INSERT INTO detalles_pedido (id_pedido, id_producto, precio_unidad, unidades, impuesto, total) " + "VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7)", nativeQuery = true)
	public int insertarDetallesPedido(int id_pedido,int id_producto,float precio_unidad,int unidades,float impuesto,double total);

	@Transactional
	@Modifying
	@Query(value = "INSERT INTO detalles_pedido (id_pedido, id_producto, precio_unidad, unidades, total) "+ "VALUES (?1, ?2, ?3, ?4, ?5)", nativeQuery = true)
	public int insertarDetallesPedidoSinImpu(int id_pedido,int id_producto,float precio_unidad,int unidades,double total);

	@Query(value = "SELECT * FROM detalles_pedido WHERE id_pedido= :id_pedido", nativeQuery = true)
	public LinkedList<DetallesPedidoVO> readLineasPedido(int id_pedido);

	@Query(value = "SELECT * FROM `detalles_pedido` INNER JOIN productos ON (productos.id=detalles_pedido.id_producto) where detalles_pedido.id_pedido= :id_pedido", nativeQuery = true)
	public LinkedList<DetallesPedidoVO> readLineasPedidoConProduct(int id_pedido);

}
