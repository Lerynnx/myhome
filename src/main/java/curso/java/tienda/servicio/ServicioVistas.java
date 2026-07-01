/**
 * 
 */
package curso.java.tienda.servicio;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import curso.java.tienda.controller.ControllerCatalogo;
import curso.java.tienda.model.DetallesPedidoVO;
import curso.java.tienda.model.MetodoPagoVO;
import curso.java.tienda.model.PedidosVO;
import curso.java.tienda.model.ProductoVO;
import curso.java.tienda.model.UsuarioVO;
import curso.java.tienda.model.dao.CategoriasDAO;
import curso.java.tienda.model.dao.DetallesPedidoDAO;
import curso.java.tienda.model.dao.MetodosPagoDAO;
import curso.java.tienda.model.dao.PedidosDAO;
import curso.java.tienda.model.dao.ProductoDAO;
import curso.java.tienda.model.dao.UsuarioDAO;
import curso.java.tienda.model.dao.repositories.CategoriasRepository;
import curso.java.tienda.model.dao.repositories.DetallesPedidoRepository;
import curso.java.tienda.model.dao.repositories.MetodosPagoRepository;
import curso.java.tienda.model.dao.repositories.PedidosRepository;
import curso.java.tienda.model.dao.repositories.ProductoRepository;
import curso.java.tienda.model.dao.repositories.UsuarioRepository;

/**
 * @author LauraE.
 *
 */
@Service
public class ServicioVistas {

	//REPOSITORIOS PARA JPA
	@Autowired public CategoriasRepository repoCategorias;
	@Autowired public DetallesPedidoRepository repoDetallPedido;
	@Autowired public PedidosRepository repoPedido;
	@Autowired public ProductoRepository repoProducto;
	@Autowired public MetodosPagoRepository repoMpago;
	@Autowired public UsuarioRepository repoUsuario;

	
	
	/**
	 * LEER LINEAS DE UN PEDIDO CON UN ID POR PARÁMETRO
	 * @param id_pedido
	 * @return
	 */
	public LinkedList<DetallesPedidoVO> readLineasPedido(int id_pedido) {
		LinkedList<DetallesPedidoVO> listaLineas = new LinkedList<DetallesPedidoVO>();
		if(id_pedido>0) {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				listaLineas = repoDetallPedido.readLineasPedido(id_pedido);
			}else {listaLineas = DetallesPedidoDAO.readLineasPedido(id_pedido);}
			
		}
		return listaLineas;
	}

	/**
	 * RECUPERAR PEDIDOS DE UN USUARIO
	 * @param id_usuario
	 * @return
	 */
	public LinkedList<PedidosVO> recuperarPedidosUsuario(int id_usuario) {
		LinkedList<PedidosVO> listaLineas = new LinkedList<PedidosVO>();
		if(id_usuario>0) {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				listaLineas = repoPedido.recuperarPedidosUsuario(id_usuario);
			}else {try {
				listaLineas = PedidosDAO.recuperarPedidosUsuario(id_usuario);
			} catch (SQLException e) {
				e.printStackTrace();
			}}
			
		}
		return listaLineas;
	}

	/**
	 * RECUPERAR TODOS LOS PRODUCTOS SIN FILTROS
	 * @return
	 */
	public LinkedList<ProductoVO> recuperarProductos() {
		LinkedList<ProductoVO> listaProductos = new LinkedList<ProductoVO>();
		if (ControllerCatalogo.acceso.equals("jpa")) {
			listaProductos.addAll(repoProducto.findAll());
		} else {
			try {
				listaProductos = ProductoDAO.recuperarProductos();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return listaProductos;
	}

	/**
	 * OBTENER PRODUCTOS FILTRADOS POR PAGINACIÓN Y OTROS FILTROS
	 * @param pageid
	 * @param total
	 * @param categ
	 * @return
	 */
	public LinkedList<ProductoVO> getProductos(int pageid, int total, int categ) {
		if (ControllerCatalogo.palabra == "") {
			if (categ > 0) {
				if(ControllerCatalogo.acceso.equals("jpa")) {
					return repoProducto.getProductosLimitadosFiltrados(categ, ControllerCatalogo.precioM, pageid -1, total);
				}else {return ProductoDAO.getProductosLimitadosFiltrados(pageid, total, categ);}
				
			} else {
				if(ControllerCatalogo.acceso.equals("jpa")) {
					return repoProducto.getProductosLimitados(ControllerCatalogo.precioM, pageid -1, total);
				}else {return ProductoDAO.getProductosLimitados(pageid, total);}
				
			}
		} else {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				return repoProducto.getProductosLimitadosPalabraClave(ControllerCatalogo.palabra, ControllerCatalogo.precioM, pageid -1, total);
			}else {return ProductoDAO.getProductosLimitadosPalabraClave(pageid, total, ControllerCatalogo.palabra);}
		}
	}

	/**
	 * DEVOLVER MÉTODOS DE PAGO DE LA BD
	 * @return
	 */
	public ArrayList<MetodoPagoVO> sacarMetodosPago() {
		if(ControllerCatalogo.acceso.equals("jpa")) {
			return (ArrayList<MetodoPagoVO>) repoMpago.findAll();
		}else {return MetodosPagoDAO.sacarMetodosPago();}
		
	}
	
	/**
	 * MÉTODO DE PAGINACIÓN QUE DEVUELVE UNA LISTA DE RESULTADOS: PRODUCTOS DE LA BD, PAGINA, NÚMERO DE PAGINAS Y CATEGORÍAS
	 * @param totalp
	 * @param pagep
	 * @param selectp
	 * @param opp
	 * @param apagina
	 * @param categ
	 * @return
	 */
	public ArrayList<String> paginar(String totalp, String pagep, String selectp, String opp, String apagina, int categ){
		int page = Integer.parseInt(pagep);
		int total = Integer.parseInt(totalp);
		
		if (!selectp.equals("v")) {
			if(ControllerCatalogo.paginacion!=Integer.parseInt(selectp)) {
				ControllerCatalogo.paginacion = Integer.parseInt(selectp);
				ControllerCatalogo.pagina=2;
				page=1;
			}
		}

		// Hacemos el movimiento de las paginas
		if (page == 1) {
		} else {
			page = page - 1;
			page = page * total + 1;
		}

		int apag = 0;
		
		if (!apagina.equals("null")) {
			apag = Integer.parseInt(apagina);
			if (total != ControllerCatalogo.totalSave) {
				ControllerCatalogo.pagina = 2;
				ControllerCatalogo.totalSave = total;
			}
			if (opp != null) {
				if (opp.equals("s")) {
					ControllerCatalogo.pagina++;
				} else if (opp.equals("a")) {
					ControllerCatalogo.pagina = ControllerCatalogo.pagina - 1;
				}
			}
			apag= ControllerCatalogo.pagina;
		} else {
			ControllerCatalogo.pagina = 2;
			apag= 2;
		}
		int numPags = 0;
		
		int product = 0;
		
		if(ControllerCatalogo.palabra!="") {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				product = repoProducto.getNumberProductosPalabraClave(ControllerCatalogo.palabra, ControllerCatalogo.precioM);
			}else {product = ProductoDAO.getNumberProductosPalabraClave(ControllerCatalogo.palabra);}
			
		}else {
			if(categ>0) {
				if(ControllerCatalogo.acceso.equals("jpa")) {
					product = repoProducto.getNumberProductosFiltrados(categ, ControllerCatalogo.precioM);
				}else {product = ProductoDAO.getNumberProductosFiltrados(categ);}
				
			}else {
				if(ControllerCatalogo.acceso.equals("jpa")) {
					product = repoProducto.getNumberProductos(ControllerCatalogo.precioM);
				}else {product = ProductoDAO.getNumberProductos();}
				
			}
		}
		if(product % ControllerCatalogo.paginacion==0) {
			numPags =  product / ControllerCatalogo.paginacion;
		}else {
			numPags = (product / ControllerCatalogo.paginacion)+1;
		}
		
		ArrayList results = new ArrayList();
		results.add(getProductos(page, ControllerCatalogo.paginacion, categ));
		results.add(ControllerCatalogo.paginacion);
		results.add(numPags);
		if(ControllerCatalogo.acceso.equals("jpa")) {
			results.add(repoCategorias.findAll());
		}else {results.add(CategoriasDAO.sacarCategorias());}
		
		
		return results;
	}

	/**
	 * EXTRAER TODOS LOS USUARIOS PASANDO UNA CONDICIÓN A LA SENTENCIA SQL
	 * @param sentencia
	 * @return
	 */
	public ArrayList<UsuarioVO> recuperarUsuarios(int id_rol) {
		if(ControllerCatalogo.acceso.equals("jpa")) {
			return repoUsuario.getUsuariosPorRol(id_rol);
		}else {return UsuarioDAO.recuperarUsuarios(id_rol);}
		
	}

	/**
	 * EXTRAER TODOS LOS EMPLEADOS Y ADMINISTRADORES
	 * @return
	 */
	public ArrayList<UsuarioVO> recuperarEmpleYAdmin() {
		if(ControllerCatalogo.acceso.equals("jpa")) {
			return repoUsuario.getEmpleadosYAdmins();
		}else {return UsuarioDAO.recuperarEmpleadosYAdmins();}
		
	}

	/**
	 * RECUPERAR TODOS LOS PEDIDOS DE UN USUARIO PASANDO UNA CONDICIÓN A LA SENTENCIA SQL
	 * @param string
	 * @return
	 */
	public LinkedList<PedidosVO> recuperarPedidosUsuario(String string) {
		LinkedList<PedidosVO> listaLineas = new LinkedList<PedidosVO>();
		if(string!=null) {
			if(ControllerCatalogo.acceso.equals("jpa")) {
				listaLineas = repoPedido.recuperarPedidosUsuario(string);
			}else {listaLineas = PedidosDAO.recuperarPedidosUsuario(string);}
		}
		return listaLineas;
	}

}
