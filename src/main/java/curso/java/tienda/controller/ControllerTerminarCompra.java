/**
 * 
 */
package curso.java.tienda.controller;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map.Entry;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import curso.java.tienda.model.DetallesPedidoVO;
import curso.java.tienda.model.PedidosVO;
import curso.java.tienda.model.ProductoCarritoVO;
import curso.java.tienda.model.ProductoVO;
import curso.java.tienda.model.dao.DetallesPedidoDAO;
import curso.java.tienda.model.dao.PedidosDAO;
import curso.java.tienda.model.dao.ProductoDAO;
import curso.java.tienda.servicio.ServicioCliente;
import curso.java.tienda.servicio.ServicioVistas;

/**
 * @author LauraE.
 *
 */
@Controller
@RequestMapping("/comprar")
public class ControllerTerminarCompra {

	@Autowired private ServicioVistas sVis;
	@Autowired private ServicioCliente sCli;
	
	@GetMapping("")
	public String verCompra(HttpSession sesion, Model model) {
		if (sesion.getAttribute("dni") != null) {
			if(((HashMap<Integer, ProductoCarritoVO>) sesion.getAttribute("carrito")).isEmpty()) {
				model.addAttribute("confirmacion", "No hay productos en el carrito");
				return "html/carrito";
			}
			model.addAttribute("mpago", sVis.sacarMetodosPago());
			return "html/terminar_compra";
		}else {
			model.addAttribute("confirmacion", "Inicie sesión para poder comprar o cree una cuenta si no tiene.");
			return "html/login";
		}
	}
	
	@PostMapping("")
	public String terminarCompra(@RequestParam(name="paymentMethod") String paymentMethod, HttpSession sesion, Model model) {
		HashMap<Integer, ProductoCarritoVO> carrito = (HashMap<Integer, ProductoCarritoVO>) sesion.getAttribute("carrito");
		if((((String)(sesion.getAttribute("nombre"))).equals("sin datos"))||(((String)(sesion.getAttribute("apellido1"))).equals("sin datos"))||(((String)(sesion.getAttribute("direccion"))).equals("sin datos"))||(((String)(sesion.getAttribute("localidad"))).equals("sin datos"))||(((String)(sesion.getAttribute("provincia"))).equals("sin datos"))||(((String)(sesion.getAttribute("telefono"))).equals("sin datos"))) {
			model.addAttribute("confirmacion", "Faltan datos de dirección, rellene sus datos en 'Perfil'");
			return "html/carrito";
		}else {
			if (sCli.ValidarCarrito(carrito, (int) sesion.getAttribute("id"), paymentMethod)) {
				// BORRAR CARRITO Y MOSTRAR MENSAJE DE CONFIRMACION
				sesion.setAttribute("carrito", new HashMap<Integer, ProductoCarritoVO>());
				model.addAttribute("confirmacion", "Compra realizada");
				return "html/carrito";
			} else {
				// MOSTRAR MENSAJE DE ERROR
				model.addAttribute("confirmacion", "Ocurrió un error al comprar");
				return "html/carrito";
			}
		}
	}
	
}
