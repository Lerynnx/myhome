/**
 * 
 */
package curso.java.tienda.servicio;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import curso.java.tienda.controller.ControllerCatalogo;
import curso.java.tienda.model.ProductoVO;
import curso.java.tienda.model.UsuarioVO;
import curso.java.tienda.model.dao.ProductoDAO;
import curso.java.tienda.model.dao.UsuarioDAO;
import curso.java.tienda.model.dao.repositories.ProductoRepository;
import curso.java.tienda.model.dao.repositories.UsuarioRepository;
import jxl.Sheet;
import jxl.Workbook;
import jxl.WorkbookSettings;
import jxl.read.biff.BiffException;

/**
 * @author LauraE.
 *
 */
@Service
public class ServicioAdmin {

	//REPOSITORIOS PARA JPA
	@Autowired public ProductoRepository repoProducto;
	@Autowired public UsuarioRepository repoUsuario;

	
	/**
	 * CAMBIAR BAJA DE UN PRODUCTO
	 * @param b
	 * @param id
	 */
	public void cambiarBaja(boolean b, int id) {
		if(id>0) {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				repoProducto.cambiarBajaProducto(b, id);
			}else {ProductoDAO.cambiarBaja(b, id);}
		}
	}

	/**
	 * CAMBIAR BAJA USUARIO
	 * @param b
	 * @param id
	 */
	public void cambiarBajaUsuario(boolean b, int id) {
		if(id>0) {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				repoUsuario.cambiarBajaUsuario(b, id);
			}else {UsuarioDAO.cambiarBaja(b, id);}
			
		}
	}

//	/**
//	 * BORRAR DETALLES PEDIDO
//	 * @param id
//	 * @return
//	 */
//	public static int borrarDetallePedido(int id) {
//		int confirmacion = 0;
//		if(id>0) {//EJEMPLO DE UNA VALIDACIÓN QUE PODRÍA HACERSE
//			try {
//				confirmacion = DetallesPedidoDAO.borrarDetallePedido(id);
//			} catch (SQLException e) {
//				e.printStackTrace();
//			}
//		}
//		return confirmacion;
//	}

	/**
	 * IMPORTAR PRODUCTOS DEL FICHERO PASADO POR PARÁMETRO (ARCHIVO EXCEL)
	 * @param fichero
	 */
	public boolean importarProductos(File fichero) {
		ArrayList<ProductoVO> productos = new ArrayList<ProductoVO>();
		
		try {
		//CREAR Workbook
		WorkbookSettings ws = new WorkbookSettings();
		ws.setEncoding("Cp1252");
		Workbook w = Workbook.getWorkbook(fichero, ws);
		

		// LEER PRIMERA HOJA EXCEL Y GUARDAR PREGUNTAS EN UNA LISTA DE PREGUNTAS
		Sheet sheet = w.getSheet(0);
		for (int f = 0; f < sheet.getRows(); f++) {//EMPEZAMOS EN FILA 0 Y COLUMNA 0
			ProductoVO p = new ProductoVO();
			for (int c = 0; c < sheet.getColumns(); c++) {
				if (c==0) {
					p.setId_categoria(Integer.parseInt(sheet.getCell(c, f).getContents()));
				}else if (c==1) {
					p.setNombre(sheet.getCell(c, f).getContents());
				}else if (c==2) {
					p.setDescripcion(sheet.getCell(c, f).getContents());
				} else if (c == 3) {
					p.setPrecio(Double.parseDouble(sheet.getCell(c, f).getContents()));
				} else if (c == 4) {
					p.setStock(Integer.parseInt(sheet.getCell(c, f).getContents()));
				} else if (c == 5) {
					p.setImpuesto(Integer.parseInt(sheet.getCell(c, f).getContents()));
				}
			}
				productos.add(p);
		}

		if(ControllerCatalogo.acceso.equals("jpa")) {
			for (ProductoVO pVO : productos) {
				repoProducto.insertarProductos(pVO.getId_categoria(), pVO.getNombre(), pVO.getDescripcion(), pVO.getPrecio(), pVO.getStock(), pVO.getImpuesto());
			}
		}else {ProductoDAO.insertarProductos(productos);}
		
		
		
		} catch (BiffException | IOException e) {
			return false;
		} catch (Exception e) {
			return false;
		}
		return true;
	}

	/**
	 * ACTUALIZAR PERFIL USUARIO INCLUIDOO SU ROL (EL PARÁMETRO DEBE INCLUIR LOS DATOS NUEVOS DEL USUARIO)
	 * @param us
	 */
	public void actualizarDatosUsuarioConRol(UsuarioVO us) {
		if (us != null) {
			try {
				if (ControllerCatalogo.acceso.equals("jpa")) {
					repoUsuario.actualizarUsuarioYRol(us.getEmail(), us.getNombre(), us.getApellido1(),
							us.getApellido2(), us.getDireccion(), us.getProvincia(), us.getLocalidad(),
							us.getTelefono(), us.getDni(), us.isBaja(), us.getId_rol(), us.getId());
				} else {
					UsuarioDAO.actualizarUsuarioConRol(us);
				}
			} catch (Exception e) {
			}
		}
	}


}
