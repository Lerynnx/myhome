/**
 * 
 */
package curso.java.tienda.controller;

import java.util.HashMap;

import javax.validation.Valid;
import javax.servlet.http.HttpSession;

import org.jasypt.util.password.StrongPasswordEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import curso.java.tienda.model.ProductoCarritoVO;
import curso.java.tienda.model.UsuarioVO;
import curso.java.tienda.servicio.ServicioComun;

/**
 * @author LauraE.
 *
 */
@Controller
@RequestMapping("/login")
public class ControllerLogin {

	@Autowired public ServicioComun sCom;
	
	@GetMapping("")
	private String mostrarLogin() {
		return "html/login.html";
	}

	@PostMapping("")
	private String validarLogin(@Valid @ModelAttribute UsuarioVO usu, BindingResult bindingResult, HttpSession sesion, Model model) {
		if(bindingResult.hasErrors()) {
			return "html/login";
		}
		UsuarioVO us = sCom.validarLogin(usu);
		if(us==null) {
			model.addAttribute("confirmacion", "Usuario no encontrado");
			return "html/login";
		}
		else {
			//PREVENCION DE SQL y/o HTML injection
			if(usu.getEmail().contains("<") || usu.getEmail().contains(">") || usu.getEmail().contains(">") || usu.getEmail().contains("'") || usu.getEmail().contains("\"") || usu.getEmail().contains("*") || usu.getClave().contains("<") || usu.getEmail().contains(">") || usu.getClave().contains(">") || usu.getClave().contains("'") || usu.getClave().contains("\"") || usu.getClave().contains("*")) {
				model.addAttribute("confirmacion", "Caracteres extraños.");
				return "html/login";
			}
			if(!(new StrongPasswordEncryptor()).checkPassword(usu.getClave(), us.getClave())) {
				model.addAttribute("confirmacion", "Contraseña incorrecta.");
				return "html/login";
			}else {
				sesion.setAttribute("id", us.getId());
			sesion.setAttribute("id_rol", us.getId_rol());
			sesion.setAttribute("email", us.getEmail());
			sesion.setAttribute("nombre", us.getNombre());
			sesion.setAttribute("apellido1", us.getApellido1());
			sesion.setAttribute("apellido2", us.getApellido2());
			sesion.setAttribute("direccion", us.getDireccion());
			sesion.setAttribute("provincia", us.getProvincia());
			sesion.setAttribute("localidad", us.getLocalidad());
			sesion.setAttribute("telefono", us.getTelefono());
			sesion.setAttribute("dni", us.getDni());

			if(ControllerCatalogo.acceso.equals("jpa")) {
				sesion.setAttribute("nav",sCom.repoNav.getOpNav((int) sesion.getAttribute("id_rol")));
			}
				if(us.getId_rol()==2||us.getId_rol()==4) {
					return "redirect:/perfil";
				}else {
					return "redirect:/";
				}
			}
		}
	}
	

	@GetMapping("/cerrarSesion")
	private String cerrarSesion(HttpSession sesion, Model model) {
		sesion.removeAttribute("id");
		sesion.removeAttribute("id_rol");
		sesion.removeAttribute("email");
		sesion.removeAttribute("nombre");
		sesion.removeAttribute("apellido1");
		sesion.removeAttribute("apellido2");
		sesion.removeAttribute("direccion");
		sesion.removeAttribute("provincia");
		sesion.removeAttribute("localidad");
		sesion.removeAttribute("telefono");
		sesion.removeAttribute("dni");
		sesion.removeAttribute("img");
		sesion.removeAttribute("carrito");

		sesion.setAttribute("id_rol", 3);
		sesion.setAttribute("carrito", new HashMap<Integer, ProductoCarritoVO>());

		if(ControllerCatalogo.acceso.equals("jpa")) {
			sesion.setAttribute("nav",sCom.repoNav.getOpNav((int) sesion.getAttribute("id_rol")));
		}
		model.addAttribute("confirmacion", "Se ha cerrado su sesión.");
		
		return "redirect:/login";
	}

}
