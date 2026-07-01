package curso.java.tienda.controller;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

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
import org.springframework.web.multipart.MultipartFile;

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
@RequestMapping("/perfil")
public class ControllerUsuario {
	
	@Autowired ServicioComun sCom;
	
	@GetMapping("")
	private String verPerfil(HttpSession sesion, Model model) {
		if(sesion.getAttribute("dni")==null) {
			model.addAttribute("confirmacion", "No puedes ver tu perfil sin haber iniciado sesión. Si no tiene cuenta, vaya a registro.");
			return "html/login";
		}else {
			File foto = new File(ServicioComun.getRuta("static/images/imagesUsers") + "/imagenUsuario"+sesion.getAttribute("id")+".png");
			if(foto.exists()) {
				sesion.setAttribute("img","images/imagesUsers/imagenUsuario"+sesion.getAttribute("id")+".png");
			}
			if(ControllerCatalogo.acceso.equals("jpa")) {
				sesion.setAttribute("nav",sCom.repoNav.getOpNav((int) sesion.getAttribute("id_rol")));
			}
			return "html/perfil";
		}
	}
	
	
	@PostMapping("/editimagen")
	private String editImagen(@RequestParam("file") MultipartFile file, Model model, HttpSession sesion) {
		String ruta = ServicioComun.getRuta("static/images/imagesUsers") + "/imagenUsuario"+sesion.getAttribute("id")+".png";
		if(!file.isEmpty()) {
				File foto = new File(ruta);
				if(foto.exists()) {
					foto.delete();
				}
				sesion.setAttribute("img","images/imagesUsers/imagenUsuario"+sesion.getAttribute("id")+".png");
				try {
					Files.copy(file.getInputStream(), Paths.get(ruta));
				} catch (IOException e) {
					e.printStackTrace();
				}
		}
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
		}
		return "html/perfil";
	}

	@PostMapping("/editall")
	private String editAll(HttpSession sesion, @ModelAttribute UsuarioVO usu, Model model) {
		UsuarioVO us = new UsuarioVO();
		us.setId((int) sesion.getAttribute("id"));
		if(usu.getNombre().equals("")) {
			us.setNombre((String) sesion.getAttribute("nombre"));
		}else {
			if(usu.getNombre().equals("admin") && (int)sesion.getAttribute("id_rol")==4) {
				//SI EL ADMINISTRADOR INTENTA DARSE PERMISOS DE SUPERADMINISTRADOR DESDE EL PERFIL, SE LE ASIGNARÁ EL NOMBRE POR DEFECTO 'SIN DATOS'
				us.setNombre("sin datos");
			}else {
				us.setNombre(usu.getNombre());
			}
			sesion.setAttribute("nombre",us.getNombre());
		}
		if(usu.getApellido1().equals("")) {
			us.setApellido1((String) sesion.getAttribute("apellido1"));
		}else {
			us.setApellido1(usu.getApellido1());
			sesion.setAttribute("apellido1",us.getApellido1());
		}
		if(usu.getApellido2().equals("")) {
			us.setApellido2((String) sesion.getAttribute("apellido2"));
		}else {
			us.setApellido2(usu.getApellido2());
			sesion.setAttribute("apellido2",us.getApellido2());
		}
		if(usu.getEmail().equals("")) {
			us.setEmail((String) sesion.getAttribute("email"));
		}else {
			us.setEmail(usu.getEmail());
			sesion.setAttribute("email",us.getEmail());
		}
		if(usu.getTelefono().equals("")) {
			us.setTelefono((String) sesion.getAttribute("telefono"));
		}else {
			us.setTelefono(usu.getTelefono());
			sesion.setAttribute("telefono",us.getTelefono());
		}
		if(usu.getDni().equals("")) {
			us.setDni((String) sesion.getAttribute("dni"));
		}else {
			us.setDni(usu.getDni());
			sesion.setAttribute("dni",us.getDni());
		}
		if(usu.getDireccion().equals("")) {
			us.setDireccion((String) sesion.getAttribute("direccion"));
		}else {
			us.setDireccion(usu.getDireccion());
			sesion.setAttribute("direccion",us.getDireccion());
		}
		if(usu.getLocalidad().equals("")) {
			us.setLocalidad((String) sesion.getAttribute("localidad"));
		}else {
			us.setLocalidad(usu.getLocalidad());
			sesion.setAttribute("localidad",us.getLocalidad());
		}
		if(usu.getProvincia().equals("")) {
			us.setProvincia((String) sesion.getAttribute("provincia"));
		}else {
			us.setProvincia(usu.getProvincia());
			sesion.setAttribute("provincia",us.getProvincia());
		}
		sCom.actualizarDatosUsuario(us);
		return "/html/perfil";
	}
	
	@GetMapping("/editpass")
	private String editPass() {
		return "/html/cambiar_pass";
	}

	@PostMapping("/editpass")
	private String editPass(HttpSession sesion, @RequestParam(name = "passO") String passO, @RequestParam(name = "pass") String pass, @RequestParam(name = "pass2") String pass2, Model model) {
		if(sesion.getAttribute("dni")!=null) {
			if(pass.equals(pass2)) {
				UsuarioVO us = sCom.validarLogin(new UsuarioVO((String) sesion.getAttribute("email")));
				if((new StrongPasswordEncryptor()).checkPassword(passO, us.getClave())) {
					//CORRECTO, CAMBIANDO CONTRASEÑA
					 sCom.cambiarPass((int)sesion.getAttribute("id"),(new StrongPasswordEncryptor()).encryptPassword(pass));
					 model.addAttribute("confirmacion", "Contraseña cambiada");
					 return "html/cambiar_pass";
				}else {
					//INCORRECTO
					model.addAttribute("confirmacion", "Contraseña antigua incorrecta");
					return "html/cambiar_pass";
				}
			}else {
				//NO CONINCIDEN LAS DOS CONTRASEÑAS NUEVAS
				model.addAttribute("confirmacion", "Contraseñas nuevas no coinciden");
				return "html/cambiar_pass";
			}
		}else{
			//EL USUARIO NO ESTÁ LOGEADO
			model.addAttribute("confirmacion", "Inicie sesión para cambiar contraseña.");
			return "html/login";
		}
	}
}
