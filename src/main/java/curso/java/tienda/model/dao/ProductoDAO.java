/**
 * 
 */
package curso.java.tienda.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map.Entry;

import curso.java.tienda.controller.ControllerCatalogo;
import curso.java.tienda.model.ProductoCarritoVO;
import curso.java.tienda.model.ProductoVO;

/**
 * @author LauraE.
 *
 */
public class ProductoDAO {
	public static LinkedList<ProductoVO> recuperarProductos() throws SQLException {
		LinkedList<ProductoVO> listaProductos = new LinkedList<ProductoVO>();
		
        PreparedStatement ps = DetallesPedidoDAO.conexion.prepareStatement("SELECT * FROM productos");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
        	ProductoVO p = new ProductoVO(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getString(4), rs.getDouble(5), rs.getInt(6), rs.getTimestamp(7), rs.getFloat(8), rs.getString(9), rs.getBoolean(10));
            
            listaProductos.add(p);
        }
        rs.close();
        
		return listaProductos;
	}

	public static void actualizarStock(HashMap<Integer, ProductoCarritoVO> carrito) throws SQLException {
		LinkedList<ProductoVO> listaProductos = recuperarProductos();
		for (Entry<Integer, ProductoCarritoVO> entry : carrito.entrySet()) {
			for(int i= 0; i<listaProductos.size();i++) {
				if(listaProductos.get(i).getId()==entry.getKey()) {
					listaProductos.get(i).setStock(listaProductos.get(i).getStock()-entry.getValue().getCantidad());
				}
			}
		}
		PreparedStatement ps = DetallesPedidoDAO.conexion.prepareStatement("UPDATE productos SET stock=? WHERE id=?");
		
		for (ProductoVO productoVO : listaProductos) {
			ps.setInt(1, productoVO.getStock());
			ps.setInt(2, productoVO.getId());
	
			ps.executeUpdate();
		}

		DetallesPedidoDAO.conexion.commit();
		ps.close();
	}

	public static void cambiarBaja(boolean b, int id) {
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement("UPDATE productos SET baja=? WHERE id=?");
		ps.setBoolean(1, b);
		ps.setInt(2, id);
		ps.executeUpdate();

		DetallesPedidoDAO.conexion.commit();
		ps.close();
		} catch (SQLException e) {
			try {
				DetallesPedidoDAO.conexion.rollback();
				e.printStackTrace();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}

	public static LinkedList<ProductoVO> getProductosLimitados(int start, int total) {
		LinkedList<ProductoVO> list = new LinkedList<ProductoVO>();
		try {
			if (DetallesPedidoDAO.conexion != null) {			
				PreparedStatement st = DetallesPedidoDAO.conexion.prepareStatement("select * from productos where precio < "+ControllerCatalogo.precioM +" AND baja=0  limit " + (start - 1) + "," + total);
				ResultSet rs = st.executeQuery();
				while (rs.next()) {
					ProductoVO e = new ProductoVO(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getString(4), rs.getDouble(5), rs.getInt(6), rs.getTimestamp(7), rs.getFloat(8), rs.getString(9), rs.getBoolean(10));
					list.add(e);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return list;
	}

	public static LinkedList<ProductoVO> getProductosLimitadosFiltrados(int start, int total, int id) {
		LinkedList<ProductoVO> list = new LinkedList<ProductoVO>();
		try {
			if (DetallesPedidoDAO.conexion != null) {			
				PreparedStatement st = DetallesPedidoDAO.conexion.prepareStatement("select * from productos where id_categoria=? AND baja=0 AND precio < "+ControllerCatalogo.precioM+"  limit " + (start - 1) + "," + total);
				st.setInt(1, id);
				ResultSet rs = st.executeQuery();
				while (rs.next()) {
					ProductoVO e = new ProductoVO(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getString(4), rs.getDouble(5), rs.getInt(6), rs.getTimestamp(7), rs.getFloat(8), rs.getString(9), rs.getBoolean(10));
					list.add(e);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return list;
	}

	public static LinkedList<ProductoVO> getProductosLimitadosPalabraClave(int start, int total, String nombre) {
		LinkedList<ProductoVO> list = new LinkedList<ProductoVO>();
		try {
			if (DetallesPedidoDAO.conexion != null) {			
				PreparedStatement st = DetallesPedidoDAO.conexion.prepareStatement("select * from productos where nombre LIKE '%"+nombre+"%' AND baja=0 AND precio < "+ControllerCatalogo.precioM +" limit " + (start - 1) + "," + total);
				ResultSet rs = st.executeQuery();
				while (rs.next()) {
					ProductoVO e = new ProductoVO(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getString(4), rs.getDouble(5), rs.getInt(6), rs.getTimestamp(7), rs.getFloat(8), rs.getString(9), rs.getBoolean(10));
					list.add(e);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return list;
	}

	public static int getNumberProductos() {try {
		if (DetallesPedidoDAO.conexion != null) {			
			PreparedStatement st = DetallesPedidoDAO.conexion.prepareStatement("select count(id) from productos where precio < "+ControllerCatalogo.precioM+" AND baja=0");
			ResultSet rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		}
	} catch (Exception e) {
		e.printStackTrace();
	}
		return 0;
	}
	

	public static int getNumberProductosFiltrados(int id) {try {
		if (DetallesPedidoDAO.conexion != null) {			
			PreparedStatement st = DetallesPedidoDAO.conexion.prepareStatement("select count(id) from productos where id_categoria=? AND baja=0 AND precio < "+ControllerCatalogo.precioM);
			st.setInt(1, id);
			ResultSet rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		}
	} catch (Exception e) {
		e.printStackTrace();
	}
		return 0;
	}
	

	public static int getNumberProductosPalabraClave(String nombre) {try {
		if (DetallesPedidoDAO.conexion != null) {			
			PreparedStatement st = DetallesPedidoDAO.conexion.prepareStatement("select count(id) from productos where nombre LIKE '%"+nombre+"%' AND baja=0 AND precio < "+ControllerCatalogo.precioM);
			ResultSet rs = st.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		}
	} catch (Exception e) {
		e.printStackTrace();
	}
		return 0;
	}

	public static void actualizarImagen(String string, int id) {
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement("UPDATE productos SET imagen=? WHERE id=?");

			ps.setString(1, string);
			ps.setInt(2, id);

			ps.executeUpdate();
			DetallesPedidoDAO.conexion.commit();
			ps.close();
		} catch (SQLException e) {
			try {
				DetallesPedidoDAO.conexion.rollback();
				e.printStackTrace();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}

	public static void actualizarProducto(ProductoVO p) {
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement("UPDATE productos SET id_categoria =?, nombre =?, descripcion =?, precio =?, stock =?, impuesto =?  WHERE id=?");

			ps.setInt(1, p.getId_categoria());
			ps.setString(2, p.getNombre());
			ps.setString(3, p.getDescripcion());
			ps.setDouble(4, p.getPrecio());
			ps.setInt(5, p.getStock());
			ps.setFloat(6, p.getImpuesto());
			ps.setInt(7, p.getId());

			ps.executeUpdate();
			DetallesPedidoDAO.conexion.commit();
			ps.close();
		} catch (SQLException e) {
			try {
				DetallesPedidoDAO.conexion.rollback();
				e.printStackTrace();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}

	public static void insertarProducto(ProductoVO p) {
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement("INSERT INTO `productos` (`id_categoria`, `nombre`, `descripcion`, `precio`, `stock`, `impuesto`) VALUES (?,?,?,?,?,?)");

			ps.setInt(1, p.getId_categoria());
			ps.setString(2, p.getNombre());
			ps.setString(3, p.getDescripcion());
			ps.setDouble(4, p.getPrecio());
			ps.setInt(5, p.getStock());
			ps.setFloat(6, p.getImpuesto());

			ps.executeUpdate();
			DetallesPedidoDAO.conexion.commit();
			ps.close();
		} catch (SQLException e) {
			try {
				DetallesPedidoDAO.conexion.rollback();
				e.printStackTrace();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}

	/**
	 * INSERTA ARRAY LIST DE PRODUCTOS EN LA BD ESPECIFICADA
	 * @param productos
	 */
	public static void insertarProductos(ArrayList<ProductoVO> productos) {
		for (int i = 0; i < productos.size(); i++) {
			PreparedStatement ps;
			try {
				ps = DetallesPedidoDAO.conexion.prepareStatement(
						"INSERT INTO `productos` (`id_categoria`, `nombre`, `descripcion`, `precio`, `stock`, `impuesto`) VALUES (?,?,?,?,?,?)");
				ProductoVO p = productos.get(i);
				ps.setInt(1, p.getId_categoria());
				ps.setString(2, p.getNombre());
				ps.setString(3, p.getDescripcion());
				ps.setDouble(4, p.getPrecio());
				ps.setInt(5, p.getStock());
				ps.setFloat(6, p.getImpuesto());

				ps.executeUpdate();
				DetallesPedidoDAO.conexion.commit();
				ps.close();
			} catch (SQLException e) {
				try {
					e.printStackTrace();
					DetallesPedidoDAO.conexion.rollback();
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		}
	}
}
