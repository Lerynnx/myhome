/**
 * 
 */
package curso.java.tienda.servicio;

import java.io.File;
import java.sql.SQLException;
import java.util.LinkedList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import curso.java.tienda.controller.ControllerCatalogo;
import curso.java.tienda.model.ProductoVO;
import curso.java.tienda.model.dao.PedidosDAO;
import curso.java.tienda.model.dao.ProductoDAO;
import curso.java.tienda.model.dao.repositories.PedidosRepository;
import curso.java.tienda.model.dao.repositories.ProductoRepository;
import jxl.Workbook;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;

/**
 * @author LauraE.
 *
 */
@Service
public class ServicioEmpleado {

	//REPOSITORIOS PARA JPA
	@Autowired public PedidosRepository repoPedido;
	@Autowired public ProductoRepository repoProducto;

	
	/*
	 * EXPORTAR PRODUCTOS DE LA BD EN EL FICHERO PASADO POR PARÁMETRO
	 */
	public void exportarProductos(File fich) {
		LinkedList<ProductoVO> lista = new LinkedList<>();
		try {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				lista.addAll(repoProducto.findAll());
			}else {lista = ProductoDAO.recuperarProductos();}

			WritableWorkbook workbook;
			try {
				workbook = Workbook.createWorkbook(fich);
				WritableSheet sheet = workbook.createSheet("Productos", 0);

				for (int f = 0; f < lista.size(); f++) {
					for (int c = 0; c < 11; c++) {
						switch (c) {
						case 0:
							sheet.addCell(new Label(c, f, String.valueOf(lista.get(f).getId())));
							break;

						case 1:
							sheet.addCell(new Label(c, f, String.valueOf(lista.get(f).getId_categoria())));
							break;

						case 2:
							sheet.addCell(new Label(c, f, lista.get(f).getNombre()));
							break;

						case 3:
							sheet.addCell(new Label(c, f, lista.get(f).getDescripcion()));
							break;

						case 4:
							sheet.addCell(new Label(c, f, String.valueOf(lista.get(f).getPrecio())));
							break;

						case 5:
							sheet.addCell(new Label(c, f, String.valueOf(lista.get(f).getStock())));
							break;

						case 6:
							sheet.addCell(new Label(c, f, String.valueOf(lista.get(f).getFecha_alta())));
							break;

						case 7:
							sheet.addCell(new Label(c, f, String.valueOf(lista.get(f).getImpuesto())));
							break;

						case 8:
							sheet.addCell(new Label(c, f, String.valueOf(lista.get(f).getImagen())));
							break;

						case 9:
							sheet.addCell(new Label(c, f, String.valueOf(lista.get(f).isBaja())));
							break;

						default:
							break;
						}
					}

				}

				workbook.write();
				workbook.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
	}

	/**
	 * ENVIAR TODOS LOS PEDIDOS EN PENDIENTE
	 */
	public void enviarPedidos() {
		//ESTE MÉTODO LO USA EL HILO
		if(ControllerCatalogo.acceso.equals("jpa")) {
			repoPedido.enviarPedidos();
		}else {PedidosDAO.enviarPedidos();}
	}

	/**
	 * ACTUALIZAR LA URL DE LA IMAGEN DE UN PRODUCTO
	 * @param string
	 * @param id
	 */
	public  void actualizarImagenProducto(String string, int id) {
		if(string!=null) {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				repoProducto.actualizarImagenProducto(string, id);
			}else {ProductoDAO.actualizarImagen(string, id);}
			
		}
	}

	/**
	 * ACTUALIZAR TODOS LOS DATOS DE UN PRODUCTO
	 * @param p
	 */
	public void actualizarProducto(ProductoVO p) {
		if(p!=null) {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				repoProducto.actualizarProducto(p.getId_categoria(),p.getNombre(),p.getDescripcion(),p.getPrecio(),p.getStock(),p.getImpuesto(),p.getId());
			}else {ProductoDAO.actualizarProducto(p);}
			
		}
	}

	/**
	 * INSERTAR NUEVO PRODUCTO, EL PARÁMETRO DEBE CONTENER LOS DATOS DEL NUEVO PRODUCTO
	 * @param p
	 */
	public void insertarProducto(ProductoVO p) {
		if(p!=null) {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				repoProducto.insertarProductos(p.getId_categoria(),p.getNombre(),p.getDescripcion(),p.getPrecio(),p.getStock(),p.getImpuesto());
			}else {ProductoDAO.insertarProducto(p);}
			
		}
	}

}
