/**
 * 
 */
package curso.java.tienda.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import curso.java.tienda.model.ProductoVO;
import curso.java.tienda.model.UsuarioVO;

/**
 * @author LauraE.
 *
 */
public class UsuarioDAO {

	public static UsuarioVO buscarUsuario(UsuarioVO us) throws SQLException {
		PreparedStatement ps = DetallesPedidoDAO.conexion
				.prepareStatement("SELECT * FROM `usuarios` WHERE email=? AND baja=0");
		ps.setString(1, us.getEmail());

		ResultSet rs = ps.executeQuery();
		UsuarioVO p = null;
		if (rs.next()) {
			p = new UsuarioVO(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4), rs.getString(5),
					rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10),
					rs.getString(11), rs.getString(12), rs.getBoolean(13));
		}
		rs.close();

		return p;
	}

	public static int registrarUsuario(UsuarioVO us) throws SQLException {
		PreparedStatement ps = DetallesPedidoDAO.conexion
				.prepareStatement("INSERT INTO usuarios (id_rol ,email, clave, dni) " + "VALUES (?, ?, ?, ?)");

		ps.setInt(1, us.getId_rol());
		ps.setString(2, us.getEmail());
		ps.setString(3, us.getClave());
		ps.setString(4, us.getDni());
		
		int i = ps.executeUpdate();
		
		DetallesPedidoDAO.conexion.commit();
		ps.close();
		return i;
	}
	
	public static int actualizarUsuario(UsuarioVO us) throws SQLException {
		
		PreparedStatement ps = DetallesPedidoDAO.conexion
				.prepareStatement("UPDATE usuarios SET email=?, nombre=?, apellido1=?, apellido2=?, direccion=?, provincia=?, localidad=?, telefono=?, dni=?, baja=? WHERE id=?");
				
		ps.setString(1,us.getEmail()); ps.setString(2,us.getNombre());
		ps.setString(3,us.getApellido1()); ps.setString(4,us.getApellido2()); ps.setString(5,us.getDireccion());
		ps.setString(6,us.getProvincia()); ps.setString(7,us.getLocalidad());ps.setString(8,us.getTelefono());
		ps.setString(9,us.getDni()); ps.setBoolean(10,us.isBaja()); ps.setInt(11, us.getId());
		
		int i = ps.executeUpdate();
		
		DetallesPedidoDAO.conexion.commit();
		ps.close();
		return i;
	}

	public static int cambiarPass(int id, String encryptPassword) throws SQLException {
		PreparedStatement ps = DetallesPedidoDAO.conexion
				.prepareStatement("UPDATE usuarios SET clave=? WHERE id=?");
				
		ps.setString(1, encryptPassword);
		ps.setInt(2,id);
		
		int i = ps.executeUpdate();
		
		DetallesPedidoDAO.conexion.commit();
		ps.close();
		return i;
	}

	public static ArrayList<UsuarioVO> recuperarUsuarios(int id) {
		ArrayList<UsuarioVO> list = new ArrayList<UsuarioVO>();
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement("SELECT * FROM `usuarios` WHERE id_rol=" + id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				UsuarioVO p = new UsuarioVO(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4),
						rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9),
						rs.getString(10), rs.getString(11), rs.getString(12), rs.getBoolean(13));
				list.add(p);
			}

			rs.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	public static ArrayList<UsuarioVO> recuperarEmpleadosYAdmins() {
		ArrayList<UsuarioVO> list = new ArrayList<UsuarioVO>();
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement("SELECT * FROM `usuarios` WHERE id_rol=2 OR id_rol=4");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				UsuarioVO p = new UsuarioVO(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4),
						rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9),
						rs.getString(10), rs.getString(11), rs.getString(12), rs.getBoolean(13));
				list.add(p);
			}

			rs.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	public static void cambiarBaja(boolean b, int id) {
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement("UPDATE usuarios SET baja=? WHERE id=?");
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

	public static void actualizarUsuarioConRol(UsuarioVO us) {

		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement(
					"UPDATE usuarios SET email=?, nombre=?, apellido1=?, apellido2=?, direccion=?, provincia=?, localidad=?, telefono=?, dni=?, baja=?, id_rol=? WHERE id=?");

			ps.setString(1, us.getEmail());
			ps.setString(2, us.getNombre());
			ps.setString(3, us.getApellido1());
			ps.setString(4, us.getApellido2());
			ps.setString(5, us.getDireccion());
			ps.setString(6, us.getProvincia());
			ps.setString(7, us.getLocalidad());
			ps.setString(8, us.getTelefono());
			ps.setString(9, us.getDni());
			ps.setBoolean(10, us.isBaja());
			ps.setInt(11, us.getId_rol());
			ps.setInt(12, us.getId());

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

	public static boolean insertarUsuario(UsuarioVO us) {
		boolean confir = true;
		PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement(
					"INSERT INTO `usuarios` (`email`, `nombre`, `apellido1`, `apellido2`, `direccion`, `provincia`, `localidad`, `telefono`, `dni`, `id`, `id_rol`, `clave`, `baja`) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0)");

			ps.setString(1, us.getEmail());
			ps.setString(2, us.getNombre());
			ps.setString(3, us.getApellido1());
			ps.setString(4, us.getApellido2());
			ps.setString(5, us.getDireccion());
			ps.setString(6, us.getProvincia());
			ps.setString(7, us.getLocalidad());
			ps.setString(8, us.getTelefono());
			ps.setString(9, us.getDni());
			ps.setInt(10, us.getId());
			ps.setInt(11, us.getId_rol());
			ps.setString(12, us.getClave());

			ps.executeUpdate();

			DetallesPedidoDAO.conexion.commit();
			ps.close();
		} catch (SQLException e) {
			try {
				DetallesPedidoDAO.conexion.rollback();
				confir = false;
			} catch (SQLException e1) {
			}
		}
		return confir;
	}
}
