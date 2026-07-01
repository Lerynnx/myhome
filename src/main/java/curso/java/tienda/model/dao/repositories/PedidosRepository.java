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

import curso.java.tienda.model.PedidosVO;

/**
 * @author LauraE.
 *
 */
@Repository
public interface PedidosRepository extends JpaRepository<PedidosVO, Integer>  {

	@Query(value = "SELECT * FROM pedidos WHERE id_usuario=?1 ORDER BY fecha DESC", nativeQuery = true)
	public LinkedList<PedidosVO> recuperarPedidosUsuario(int id_us);

	@Query(value = "SELECT valor FROM configuracion WHERE clave='factura'", nativeQuery = true)
	public String asignarNumFactura();

	@Transactional
	@Modifying
	@Query(value = "UPDATE configuracion SET valor=?1 WHERE clave='factura' ", nativeQuery = true)
	public int cambiarNumFactura(String val);

	@Transactional
	@Modifying
	@Query(value = "INSERT INTO pedidos (id_usuario, metodo_pago, estado, num_factura, total) " + "VALUES (?1, ?2, ?3, ?4, ?5)", nativeQuery = true)
	public int insertarPedido(int id, String metodo_pago, String estado, String factura, double total);

	@Query(value = "SELECT * FROM pedidos WHERE id_usuario=?1 ORDER BY fecha DESC LIMIT 1", nativeQuery = true)
	public PedidosVO recuperarUltimoPedido(int id_us);

	@Query(value = "SELECT id FROM pedidos WHERE id_usuario=?1 ORDER BY fecha DESC LIMIT 1", nativeQuery = true)
	public int recuperarIdUltimoPedido(int id_us);

	@Transactional
	@Modifying
	@Query(value = "UPDATE pedidos SET estado=?1 WHERE id=?2 ", nativeQuery = true)
	public int cambiarEstadoPedido(String estado, int id_us);

	@Query(value = "SELECT * FROM pedidos WHERE estado= :estado", nativeQuery = true)
	public LinkedList<PedidosVO> recuperarPedidosUsuario(String estado);

	@Transactional
	@Modifying
	@Query(value = "UPDATE pedidos SET estado='enviado' WHERE estado='pendiente envio'", nativeQuery = true)
	public int enviarPedidos();

}
