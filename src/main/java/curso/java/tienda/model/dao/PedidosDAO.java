/**
 * 
 */
package curso.java.tienda.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

import curso.java.tienda.model.DetallesPedidoVO;
import curso.java.tienda.model.PedidosVO;
import curso.java.tienda.servicio.ServicioVistas;

/**
 * @author LauraE.
 *
 */
public class PedidosDAO {

	public static LinkedList<PedidosVO> recuperarPedidosUsuario(int id_usuario) throws SQLException {
		LinkedList<PedidosVO> listaPedidos = new LinkedList<PedidosVO>();
		
        PreparedStatement ps = DetallesPedidoDAO.conexion.prepareStatement("SELECT * FROM pedidos WHERE id_usuario=? ORDER BY fecha DESC");
        ps.setInt(1, id_usuario);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
        	PedidosVO p = new PedidosVO();
            p.setId(rs.getInt(1));
            p.setId_usuario(rs.getInt(2));
            p.setFecha(rs.getTimestamp(3));
            p.setMetodo_pago(rs.getString(4));
            p.setEstado(rs.getString(5));
            p.setNum_factura(rs.getString(6));
            p.setTotal(rs.getDouble(7));
            
            LinkedList<DetallesPedidoVO> detallesPedido = DetallesPedidoDAO.readLineasPedidoConProduct(p.getId());
            p.setListaLineas(detallesPedido);
            
            listaPedidos.add(p);
        }
        rs.close();
        
		return listaPedidos;
	}

	public static int insertarPedidoYSacarId(PedidosVO p) throws SQLException {
		String factura = asignarNumFactura();
		PreparedStatement ps = DetallesPedidoDAO.conexion
				.prepareStatement("INSERT INTO pedidos (id_usuario, metodo_pago, estado, num_factura, total) " + "VALUES (?, ?, ?, ?, ?)");

		ps.setInt(1, p.getId_usuario());
		ps.setString(2, p.getMetodo_pago());
		ps.setString(3, p.getEstado());
		ps.setString(4, factura);
		ps.setDouble(5, p.getTotal());
		
		ps.executeUpdate();
		
		DetallesPedidoDAO.conexion.commit();
		
		ps.close();
		
		//OBTENER ID PEDIDO
		return recuperarUltimoPedido(p);
	}
	
public static String asignarNumFactura() {
	PreparedStatement ps;
    String fact="";
	try {
		ps = DetallesPedidoDAO.conexion.prepareStatement("SELECT valor FROM configuracion WHERE clave='factura'");
	
    
    ResultSet rs = ps.executeQuery();
    while(rs.next()) {
    	fact = rs.getString(1);
    }

    rs.close();
    
    PreparedStatement ps2;
	try {
		ps2 = DetallesPedidoDAO.conexion
				.prepareStatement("UPDATE configuracion SET valor=? WHERE clave='factura'");
			
	ps2.setString(1,String.valueOf(Integer.parseInt(fact) + 1));
	
	ps2.executeUpdate();
	
	DetallesPedidoDAO.conexion.commit();
	ps2.close();
	} catch (SQLException e) {
		try {
			DetallesPedidoDAO.conexion.rollback();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
	}
	} catch (SQLException e) {
		e.printStackTrace();
	}
	return fact;
}

	private static int recuperarUltimoPedido(PedidosVO p) throws SQLException {
		PreparedStatement ps = DetallesPedidoDAO.conexion.prepareStatement("SELECT * FROM pedidos WHERE id_usuario=? ORDER BY fecha DESC LIMIT 1");
        ps.setInt(1, p.getId_usuario());

        ResultSet rs = ps.executeQuery();
        
        int id=0;
        while(rs.next()) {
        	id = rs.getInt(1);
        }

        rs.close();
		return id;
	}

	public static void cambiarEstadoPedido(int id, String estado) {
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion
					.prepareStatement("UPDATE pedidos SET estado=? WHERE id=?");
				
		ps.setString(1,estado);
		ps.setInt(2,id);
		
		ps.executeUpdate();
		
		DetallesPedidoDAO.conexion.commit();
		ps.close();
		} catch (SQLException e) {
			try {
				DetallesPedidoDAO.conexion.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}

	public static LinkedList<PedidosVO> recuperarPedidosUsuario(String string) {
		LinkedList<PedidosVO> listaPedidos = new LinkedList<PedidosVO>();

		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement("SELECT * FROM pedidos where estado='"+string+"'");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				PedidosVO p = new PedidosVO();
				p.setId(rs.getInt(1));
				p.setId_usuario(rs.getInt(2));
				p.setFecha(rs.getTimestamp(3));
				p.setMetodo_pago(rs.getString(4));
				p.setEstado(rs.getString(5));
				p.setNum_factura(rs.getString(6));
				p.setTotal(rs.getDouble(7));

				listaPedidos.add(p);
			}
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listaPedidos;
	}

	/**
	 * METODO ENVÍO PEDIDOS DEL HILO
	 */
	public static void enviarPedidos() {
		System.out.println("Hilo modificando pedidos");
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion
					.prepareStatement("UPDATE pedidos SET estado='enviado' WHERE estado='pendiente envio'");
				
		ps.executeUpdate();
		
		DetallesPedidoDAO.conexion.commit();
		ps.close();
		} catch (SQLException e) {
			try {
				DetallesPedidoDAO.conexion.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
