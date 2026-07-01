/**
 * 
 */
package curso.java.tienda.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import curso.java.tienda.model.OpcionesNavVO;

/**
 * @author LauraE.
 *
 */
public class OpcionesNavDAO {

	public static ArrayList<OpcionesNavVO> getOpciones(int id_rol){
		ArrayList<OpcionesNavVO> listaLineas = new ArrayList<OpcionesNavVO>();
		
        PreparedStatement ps;
		try {
			ps = DetallesPedidoDAO.conexion.prepareStatement("SELECT * FROM opciones_menu WHERE id_rol=?");
		
        ps.setInt(1, id_rol);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
        	OpcionesNavVO o = new OpcionesNavVO(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getString(4));
            listaLineas.add(o);
        }
        rs.close();
        } catch (SQLException e) {
			e.printStackTrace();
		}
		return listaLineas;
	}

}
