package curso.java.tienda.controller;

import java.util.ArrayList;

import javax.servlet.http.HttpSession;

import org.jasypt.util.password.StrongPasswordEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import curso.java.tienda.model.UsuarioVO;
import curso.java.tienda.servicio.ServicioComun;

/**
 * 
 */

/**
 * @author LauraE.
 *
 */
@Controller
@RequestMapping("/registro")
public class ControllerRegistro {

	@Autowired private ServicioComun sCom;
	
	@GetMapping("")
	private String mostrarRegistro() {
		return "html/registro";
	}
	
	@PostMapping("")
	private String registrarUsuario(@ModelAttribute UsuarioVO usu, @RequestParam(name = "pass") String pass, Model model) {
		if(pass.equals(usu.getClave())) {
			usu.setId_rol(1);
			usu.setClave((String)(new StrongPasswordEncryptor()).encryptPassword(usu.getClave()));
			if(sCom.validarRegistro(usu)>0) {
				String[] destinatario = {usu.getEmail()};
				curso.java.tienda.servicio.EnvioEmailsJavaXmail.enviarEmailJavaX("My Home, e-commerce Laura E.", "Bienvenid@ a My Home,<br/><br/>Usted ha sido registrad@ con esta dirección de correo en nuestra tienda, muchas gracias por elegirnos.<br/><br/>¡No te quedes sin nuestros productos a un precio inmejorable!<br/><br/>Un saludo,<br/>Laura E.", destinatario, new String[] {""}, new String[] {""}, new ArrayList<String>(), true);
				return "html/login";
			}else {
				model.addAttribute("confirmacion", "Error, es posible que el email ya esté registrado. Inicie sesión o recupere su contraseña si no la recuerda.");
				return "html/registro";
			}
		}else {
			model.addAttribute("confirmacion", "Las contraseñas no coinciden.");
			return "html/registro";
		}
	}
}
