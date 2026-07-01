/**
 * 
 */
package curso.java.tienda.controller;

import java.util.HashMap;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import curso.java.tienda.model.ProductoCarritoVO;

/**
 * @author LauraE.
 *
 */
@Controller
@RequestMapping("/carrito")
public class ControllerCarrito {
	@GetMapping("")
	public String deleteFromCart(HttpSession sesion) {
		return "html/carrito";
	}
	
	//BORRAR
	@GetMapping("/delete")
	public String deleteFromCart(HttpSession sesion,@RequestParam(name="id") int id) {
		if(id>0) {
			HashMap<Integer,ProductoCarritoVO> carrito = (HashMap<Integer, ProductoCarritoVO>) sesion.getAttribute("carrito");
			if(carrito.get(id).getCantidad()-1>0) {
				carrito.get(id).setCantidad(carrito.get(id).getCantidad()-1);
			}else {
				//ELIMINAMOS EL PRODUCTO DEL CARRITO
				carrito.remove(id);
			}
		}
		return "html/carrito";
	}

	//BORRAR
	@GetMapping("/deleteAll")
	public String deleteProducsFromCart(HttpSession sesion,@RequestParam(name="id") int id) {
		if(id>0) {
			HashMap<Integer,ProductoCarritoVO> carrito = (HashMap<Integer, ProductoCarritoVO>) sesion.getAttribute("carrito");
			carrito.remove(id);
		}
		return "html/carrito";
	}
	
	//VACIAR CARRITO
	@GetMapping("/vaciar")
	public String deleteCart(HttpSession sesion) {
		((HashMap<Integer, ProductoCarritoVO>) sesion.getAttribute("carrito")).clear();
		return "html/carrito";
	}
}
