/**
 * 
 */
package curso.java.tienda.model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

import curso.java.tienda.model.DetallesPedidoVO;
import curso.java.tienda.model.ProductoVO;
import curso.java.tienda.model.conexion.Conexion;

/**
 * @author LauraE.
 *
 */
public class DetallesPedidoDAO {
	//VARIABLE CONEXION UTILIZADA POR TODOS LOS DAO
	public static Connection conexion = Conexion.getConexion();

	/**
	 * INSERTAR LOS DETALLES PASADOS POR PARÁMETRO DE UN PEDIDO
	 * @param dp
	 * @return
	 * @throws SQLException
	 */
	public static int insertarDetallesPedido(DetallesPedidoVO dp){
		int resultado=0;
		PreparedStatement ps;
		try {
			ps = conexion
					.prepareStatement("INSERT INTO detalles_pedido (id_pedido, id_producto, precio_unidad, unidades, impuesto, total) " + "VALUES (?, ?, ?, ?, ?, ?, ?)");
		
		ps.setInt(1, dp.getId_pedido());
		ps.setInt(2, dp.getId_producto());
		ps.setFloat(3, dp.getPrecio_unidad());
		ps.setInt(4, dp.getUnidades());
		ps.setFloat(5, dp.getImpuesto());
		ps.setDouble(6, dp.getTotal());
		
		resultado = ps.executeUpdate();
		
		conexion.commit();
		ps.close();
		} catch (SQLException e) {
			try {
				conexion.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
		return resultado;
	}

	/**
	 * INSERTAR UNA LISTA DE DETALLES DE PEDIDOS PASADA POR PARÁMETRO
	 * @param lista
	 * @return
	 */
	public static boolean insertarDetallesPedido(LinkedList<DetallesPedidoVO> lista) {
		boolean resultado = false;
		PreparedStatement ps;
		try {
			ps = conexion.prepareStatement(
					"INSERT INTO detalles_pedido (id_pedido, id_producto, precio_unidad, unidades, total) "
							+ "VALUES (?, ?, ?, ?, ?)");

			for (DetallesPedidoVO dp : lista) {
				ps.setInt(1, dp.getId_pedido());
				ps.setInt(2, dp.getId_producto());
				ps.setFloat(3, dp.getPrecio_unidad());
				ps.setInt(4, dp.getUnidades());
				ps.setDouble(5, dp.getTotal());

				ps.executeUpdate();
			}

			conexion.commit();
			ps.close();
		} catch (SQLException e) {
			try {
				conexion.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}

		resultado = true;
		return resultado;
	}

	/**
	 * LEER LINEAS DE UN PEDIDO CON EL ID PASADO POR PARÁMETRO
	 * @param id_pedido
	 * @return
	 */
	public static LinkedList<DetallesPedidoVO> readLineasPedido(int id_pedido){
		LinkedList<DetallesPedidoVO> listaLineas = new LinkedList<DetallesPedidoVO>();

		PreparedStatement ps;
		try {
			ps = conexion.prepareStatement("SELECT * FROM detalles_pedido WHERE id_pedido=?");

			ps.setInt(1, id_pedido);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				DetallesPedidoVO dp = new DetallesPedidoVO();
				dp.setId(rs.getInt(1));
				dp.setId_pedido(rs.getInt(2));
				dp.setId_producto(rs.getInt(3));
				dp.setPrecio_unidad(rs.getFloat(4));
				dp.setUnidades(rs.getInt(5));
				dp.setImpuesto(rs.getFloat(6));
				dp.setTotal(rs.getDouble(7));
				listaLineas.add(dp);
			}
			rs.close();
		} catch (SQLException e) {
			try {
				conexion.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
		return listaLineas;
	}

//	/**
//	 * ACTUALIZAR CANTIDAD DE DETALLE PEDIDO
//	 * 
//	 * @param id
//	 * @param cantidad
//	 * @return
//	 */
//	public static int actualizarCantidadDetallePedido(int id, int cantidad) {
//		PreparedStatement ps;
//		int resultado = 0;
//		try {
//			ps = conexion.prepareStatement("UPDATE detalles_pedido SET unidades = ? WHERE id=?");
//			ps.setInt(1, cantidad);
//			ps.setInt(2, id);
//
//			resultado = ps.executeUpdate();
//
//			conexion.commit();
//			ps.close();
//		} catch (SQLException e) {
//			try {
//				conexion.rollback();
//			} catch (SQLException e1) {
//				e1.printStackTrace();
//			}
//		}
//
//		return resultado;
//	}
	
//	/**
//	 * BORRAR DETALLES DE UN PEDIDO ESPECIFICADO POR ID PASADO POR PARÁMETRO
//	 * 
//	 * @param id
//	 * @return
//	 */
//	public static int borrarDetallePedido(int id) {
//		PreparedStatement ps;
//		int eliminado = 0;
//		try {
//			ps = conexion.prepareStatement("DELETE FROM detalles_pedido WHERE id=?");
//			ps.setInt(1, id);
//
//			eliminado = ps.executeUpdate();
//
//			conexion.commit();
//			ps.close();
//		} catch (SQLException e) {
//			try {
//				conexion.rollback();
//			} catch (SQLException e1) {
//				e1.printStackTrace();
//			}
//		}
//
//		return eliminado;
//	}

	public static LinkedList<DetallesPedidoVO> readLineasPedidoConProduct(int id_pedido){
		LinkedList<DetallesPedidoVO> listaLineas = new LinkedList<DetallesPedidoVO>();

		PreparedStatement ps;
		try {
			ps = conexion.prepareStatement(
					"SELECT * FROM `detalles_pedido` INNER JOIN productos ON (productos.id=detalles_pedido.id_producto) where detalles_pedido.id_pedido=?");

			ps.setInt(1, id_pedido);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				DetallesPedidoVO dp = new DetallesPedidoVO();
				ProductoVO pv = new ProductoVO();
				dp.setId(rs.getInt(1));
				dp.setId_pedido(rs.getInt(2));
				dp.setId_producto(rs.getInt(3));
				dp.setPrecio_unidad(rs.getFloat(4));
				dp.setUnidades(rs.getInt(5));
				dp.setImpuesto(rs.getFloat(6));
				dp.setTotal(rs.getDouble(7));
				pv.setId(rs.getInt(8));
				pv.setId_categoria(rs.getInt(9));
				pv.setNombre(rs.getString(10));
				pv.setDescripcion(rs.getString(11));
				pv.setPrecio(rs.getDouble(12));
				pv.setStock(rs.getInt(13));
				pv.setFecha_alta(rs.getTimestamp(14));
				pv.setImpuesto(rs.getFloat(15));
				pv.setImagen(rs.getString(16));
				dp.setProducto(pv);
				listaLineas.add(dp);
			}
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listaLineas;
	}

	//CONSULTA CORTA Y LARGA CON TODOS LOS JOIN PARA SACAR PEDIDO
	//SELECT * FROM `detalles_pedido` INNER JOIN productos ON (productos.id=detalles_pedido.id_producto) where detalles_pedido.id_pedido=?
	//SELECT * FROM `pedidos` INNER JOIN detalles_pedido ON (pedidos.id=detalles_pedido.id_pedido) INNER JOIN productos ON (productos.id=detalles_pedido.id_producto) where pedidos.id_usuario=?
}
