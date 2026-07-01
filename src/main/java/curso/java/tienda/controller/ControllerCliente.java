/**
 * 
 */
package curso.java.tienda.controller;

import java.util.LinkedList;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import curso.java.tienda.model.DetallesPedidoVO;
import curso.java.tienda.model.PedidosVO;
import curso.java.tienda.servicio.ServicioComun;
import curso.java.tienda.servicio.ServicioVistas;


/**
 * @author LauraE.
 *
 */
@Controller
@RequestMapping("/pedidos")
public class ControllerCliente {

	@Autowired private ServicioComun sCom;
	@Autowired private ServicioVistas sVis;
	
	@GetMapping("")
	private String mostrarPedidos(HttpSession sesion, Model model) {
		LinkedList<PedidosVO> pedidos = sVis.recuperarPedidosUsuario((int)sesion.getAttribute("id"));
		for(int i = 0; i<pedidos.size(); i++) {
			LinkedList<DetallesPedidoVO> detallPedid = sVis.repoDetallPedido.readLineasPedido(pedidos.get(i).getId());
			for(int x = 0; x<detallPedid.size(); x++) {
				detallPedid.get(x).setProducto(sVis.repoProducto.getById(detallPedid.get(x).getId_producto()));
			}
			pedidos.get(i).setListaLineas(detallPedid);
		}
		
		model.addAttribute("pedidos",pedidos);
		return "html/pedidos.html";
	}

	@GetMapping("/cancelar")
	private String cancelarPedidos(HttpSession sesion,@RequestParam(name = "ped") String id_ped , Model model) {
		sCom.cambiarEstadoPedido(Integer.parseInt(id_ped), "pendiente cancelación");
		return "redirect:/pedidos";
	}

}
