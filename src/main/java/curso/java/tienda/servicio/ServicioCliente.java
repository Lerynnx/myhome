/**
 * 
 */
package curso.java.tienda.servicio;

import java.math.RoundingMode;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map.Entry;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import curso.java.tienda.controller.ControllerCatalogo;
import curso.java.tienda.model.DetallesPedidoVO;
import curso.java.tienda.model.PedidosVO;
import curso.java.tienda.model.ProductoCarritoVO;
import curso.java.tienda.model.ProductoVO;
import curso.java.tienda.model.dao.DetallesPedidoDAO;
import curso.java.tienda.model.dao.PedidosDAO;
import curso.java.tienda.model.dao.ProductoDAO;
import curso.java.tienda.model.dao.repositories.DetallesPedidoRepository;
import curso.java.tienda.model.dao.repositories.PedidosRepository;
import curso.java.tienda.model.dao.repositories.ProductoRepository;

/**
 * @author LauraE.
 *
 */
@Service
public class ServicioCliente {

	//REPOSITORIOS PARA JPA
	@Autowired public DetallesPedidoRepository repoDetallPedido;
	@Autowired public PedidosRepository repoPedido;
	@Autowired public ProductoRepository repoProducto;

	
	/**
	 * TRAMITAR COMPRA, PASAR POR PARÁMETRO CARRITO ID DEL CLIENTE Y MÉTODO DE PAGO
	 * SELECCIONADO
	 * 
	 * @param carrito
	 * @param id
	 * @param metopago
	 * @return
	 */
	public boolean ValidarCarrito(HashMap<Integer, ProductoCarritoVO> carrito, int id, String metopago) {
		boolean correcto = false;
		if (!carrito.isEmpty()) {
			try {
				correcto = realizarCompra(carrito, id, metopago);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return correcto;
	}


	public boolean realizarCompra(HashMap<Integer, ProductoCarritoVO> carrito, int id, String metopago) throws SQLException {
		PedidosVO p = crearPedidoDeCarrito(carrito,id,calcularTotal(carrito), metopago);
		LinkedList<DetallesPedidoVO> listaLineas = null;
		if(ControllerCatalogo.acceso.equals("jpa")) {
			synchronized (new Object()) {
				repoPedido.insertarPedido(p.getId_usuario(), p.getMetodo_pago(), p.getEstado(), p.getNum_factura(),p.getTotal());
				listaLineas = crearLineasPedido(carrito,id, repoPedido.recuperarIdUltimoPedido(id));
				
				LinkedList<ProductoVO> listaProductos = new LinkedList<ProductoVO>();
				LinkedList<ProductoVO> listaProductosActualizados = new LinkedList<ProductoVO>();
				listaProductos.addAll(repoProducto.findAll());
				for (Entry<Integer, ProductoCarritoVO> entry : carrito.entrySet()) {
					for(int i= 0; i<listaProductos.size();i++) {
						if(listaProductos.get(i).getId()==entry.getKey()) {
							listaProductos.get(i).setStock(listaProductos.get(i).getStock()-entry.getValue().getCantidad());
							listaProductosActualizados.add(listaProductos.get(i));
						}
					}
				}
				for (ProductoVO productoVO : listaProductosActualizados) {
					repoProducto.actualizarStockProducto(productoVO.getStock(), productoVO.getId());
				}
				boolean conf= true;
				try {
					for (DetallesPedidoVO dPedidoVO : listaLineas) {
						repoDetallPedido.insertarDetallesPedidoSinImpu(dPedidoVO.getId_pedido(), dPedidoVO.getId_producto(), dPedidoVO.getPrecio_unidad(), dPedidoVO.getUnidades(), dPedidoVO.getTotal());
					}
				}catch(Exception e) {conf=false;}
				return conf;
			}
		}else {
			listaLineas = crearLineasPedido(carrito,id, PedidosDAO.insertarPedidoYSacarId(p));
			ProductoDAO.actualizarStock(carrito);
			return DetallesPedidoDAO.insertarDetallesPedido(listaLineas);	
		}
		
		
	}

	private static double calcularTotal(HashMap<Integer, ProductoCarritoVO> carrito) {
		double total=0;
		for (Entry<Integer, ProductoCarritoVO> entry : carrito.entrySet()) {
			total += entry.getValue().getPrecio()*entry.getValue().getCantidad();
		}

		DecimalFormat df = new DecimalFormat("#.##");
		df.setRoundingMode(RoundingMode.CEILING);
		
		return Double.parseDouble(df.format(total).replaceAll(",", "."));
	}

	private static LinkedList<DetallesPedidoVO> crearLineasPedido(HashMap<Integer, ProductoCarritoVO> carrito, int id, int idPedido) {
		LinkedList<DetallesPedidoVO> listaLineas = new LinkedList<DetallesPedidoVO>();
		for (Entry<Integer, ProductoCarritoVO> entry : carrito.entrySet()) {
			DetallesPedidoVO linea = new DetallesPedidoVO(idPedido, (int)entry.getKey(), (float)entry.getValue().getPrecio(), entry.getValue().getCantidad(), 0f, entry.getValue().getPrecio()*entry.getValue().getCantidad());
			listaLineas.add(linea);
		}
		return listaLineas;
	}

	private PedidosVO crearPedidoDeCarrito(HashMap<Integer, ProductoCarritoVO> carrito, int id, double total, String metopago) {
		PedidosVO p = null;
		if (ControllerCatalogo.acceso.equals("jpa")) {
			String numF = repoPedido.asignarNumFactura();
			p = new PedidosVO(id, null, metopago, "pendiente envio", numF, total);
			repoPedido.cambiarNumFactura(String.valueOf(Integer.parseInt(numF) + 1));
		} else {
			String numF = PedidosDAO.asignarNumFactura();
			p = new PedidosVO(id, null, metopago, "pendiente envio", numF, total);
		}

		return p;
	}

	/**
	 * INSERTAR LOS DETALLES PEDIDO QUE PASAMOS POR PARÁMETRO
	 * 
	 * @param dp
	 * @return
	 */
	public int insertarDetallesPedido(DetallesPedidoVO dp) {
		int confirmacion = 0;
		if (dp.getUnidades() > 0) {
			if (ControllerCatalogo.acceso.equals("jpa")) {
				confirmacion = repoDetallPedido.insertarDetallesPedido(dp.getId_pedido(),
						dp.getId_producto(), dp.getPrecio_unidad(), dp.getUnidades(), dp.getImpuesto(), dp.getTotal());
			} else {
				confirmacion = DetallesPedidoDAO.insertarDetallesPedido(dp);
			}
		}
		return confirmacion;
	}

//	/**
//	 * ACTUALIZAR CANTIDAD DE DETALLE DE PEDIDO
//	 * @param id
//	 * @param cantidad
//	 * @return
//	 */
//	public static int actualizarCantidadDetallePedido(int id, int cantidad) {
//		int confirmacion = 0;
//		if(id>0) {//EJEMPLO DE UNA VALIDACIÓN QUE PODRÍA HACERSE
//			try {
//				confirmacion = DetallesPedidoDAO.actualizarCantidadDetallePedido(id, cantidad);
//			} catch (SQLException e) {
//				e.printStackTrace();
//			}
//		}
//		return confirmacion;
//	}

	
}
