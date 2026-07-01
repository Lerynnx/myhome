/**
 * 
 */
package curso.java.tienda.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.util.ArrayList;

import javax.servlet.http.HttpSession;

import org.jasypt.util.password.StrongPasswordEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import curso.java.tienda.model.Password;
import curso.java.tienda.model.ProductoVO;
import curso.java.tienda.model.UsuarioVO;
import curso.java.tienda.servicio.ServicioAdmin;
import curso.java.tienda.servicio.ServicioComun;
import curso.java.tienda.servicio.ServicioEmpleado;
import curso.java.tienda.servicio.ServicioVistas;

/**
 * @author LauraE.
 *
 */
@Controller
@RequestMapping("/administracion")
public class ControllerAdministracion {

	private static String ruta = "";
	@Autowired private ServicioAdmin sAdm;
	@Autowired private ServicioComun sCom;
	@Autowired private ServicioEmpleado sEmp;
	@Autowired private ServicioVistas sVis;
	
	
	@GetMapping("/gestProductos")
	private String gestProductos(Model model, @RequestParam(name = "accion", required = false, defaultValue = "n") String accion,  @RequestParam(name = "id", required = false, defaultValue = "0") int id) {
		switch (accion) {
		case "a":
			sAdm.cambiarBaja(false, id);
			break;
		case "b":
			sAdm.cambiarBaja(true, id);
			break;
		default:
			break;
		}
		model.addAttribute("productos", sVis.recuperarProductos());
		return "html/gest_productos.html";
	}

	@GetMapping("/gestProductos/actualizar")
	private String gestProductosActualiz(Model model, HttpSession sesion,
			@RequestParam(name = "id") String id,
			@RequestParam(name = "categ") String categ,
			@RequestParam(name = "name") String nombre,
			@RequestParam(name = "desc") String desc,
			@RequestParam(name = "precio") String prec,
			@RequestParam(name = "stock") String stock,
			@RequestParam(name = "imp") String imp,
			@RequestParam(name = "img") String img) {

		sesion.setAttribute("prodc", null);
		ProductoVO p = new ProductoVO(Integer.parseInt(id), Integer.parseInt(categ), nombre, desc, Double.valueOf(prec), Integer.parseInt(stock), Float.valueOf(imp), img);
		sesion.setAttribute("prodc", p);
		
		return "html/actualizar_producto.html";
	}

	@GetMapping("/gestProductos/newProducto")
	private String gestProductosActualiz(HttpSession sesion) {
		return "html/newProducto.html";
	}

	@PostMapping("/gestProductos/actualizar")
	private String gestProductosActualiz(Model model, @ModelAttribute ProductoVO p, HttpSession sesion) {
		p.setId( ((ProductoVO)sesion.getAttribute("prodc")).getId());
		sEmp.actualizarProducto(p);
		return "redirect:/administracion/gestProductos";
	}

	@PostMapping("/gestProductos/crear")
	private String gestProductosCrear(Model model, @ModelAttribute ProductoVO p) {
		sEmp.insertarProducto(p);
		return "redirect:/administracion/gestProductos";
	}

	@PostMapping("/gestProductos/actualizarImg")
	private String editImagen(@RequestParam("file") MultipartFile file, Model model, HttpSession sesion) {
		String ruta = ServicioComun.getRuta("static/images/imagesProducts") + "/producto"+((ProductoVO)sesion.getAttribute("prodc")).getId()+".jpg";
		if(!file.isEmpty()) {
				File foto = new File(ruta);
				if(foto.exists()) {
					foto.delete();
				}
				sEmp.actualizarImagenProducto("/images/imagesProducts/producto"+((ProductoVO)sesion.getAttribute("prodc")).getId()+".jpg", ((ProductoVO)sesion.getAttribute("prodc")).getId());
				((ProductoVO)sesion.getAttribute("prodc")).setImagen("/images/imagesProducts/producto"+((ProductoVO)sesion.getAttribute("prodc")).getId()+".jpg");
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
		return "redirect:/administracion/gestProductos";
	}

	
	
	

	@GetMapping("/gestClientes")
	private String gestClientes(Model model, HttpSession sesion, @RequestParam(name = "accion", required = false, defaultValue = "n") String accion,  @RequestParam(name = "id", required = false, defaultValue = "0") int id) {
		switch (accion) {
		case "a":
			sAdm.cambiarBajaUsuario(false, id);
			break;
		case "b":
			sAdm.cambiarBajaUsuario(true, id);
			break;
		default:
			break;
		}
		model.addAttribute("usuarios", sVis.recuperarUsuarios(1));
		
		
		return "html/gest_clientes.html";
	}

	@GetMapping("/gestEmpleados")
	private String gestEmpleados(Model model, HttpSession sesion, @RequestParam(name = "accion", required = false, defaultValue = "n") String accion,  @RequestParam(name = "id", required = false, defaultValue = "0") int id) {
		switch (accion) {
		case "a":
			sAdm.cambiarBajaUsuario(false, id);
			break;
		case "b":
			sAdm.cambiarBajaUsuario(true, id);
			break;
		default:
			break;
		}
		model.addAttribute("usuarios", sVis.recuperarEmpleYAdmin());
		
		return "html/gest_empleados.html";
	}

	@GetMapping("/gestClientes/actualizar")
	private String gestUsuariosActualz(Model model, HttpSession sesion,
			@RequestParam(name = "id") String id,
			@RequestParam(name = "rol") String rol,
			@RequestParam(name = "email") String email,
			@RequestParam(name = "name") String name,
			@RequestParam(name = "ape1") String ape1,
			@RequestParam(name = "ape2") String ape2,
			@RequestParam(name = "direc") String direc,
			@RequestParam(name = "provi") String provi,
			@RequestParam(name = "telef") String telef,
			@RequestParam(name = "dni") String dni,
			@RequestParam(name = "baja") String baja,
			@RequestParam(name = "locali") String locali) {

		sesion.setAttribute("us", null);
		UsuarioVO p = new UsuarioVO(Integer.parseInt(id), Integer.parseInt(rol), email, name, ape1, ape2, direc, provi, locali, telef, dni, Boolean.parseBoolean(baja));
		sesion.setAttribute("us", p);
		
		return "html/actualizar_cliente.html";
	}

	@GetMapping("/gestEmpleados/actualizar")
	private String gestEmpleadosActualz(Model model, HttpSession sesion,
			@RequestParam(name = "id") String id,
			@RequestParam(name = "rol") String rol,
			@RequestParam(name = "email") String email,
			@RequestParam(name = "name") String name,
			@RequestParam(name = "ape1") String ape1,
			@RequestParam(name = "ape2") String ape2,
			@RequestParam(name = "direc") String direc,
			@RequestParam(name = "provi") String provi,
			@RequestParam(name = "telef") String telef,
			@RequestParam(name = "dni") String dni,
			@RequestParam(name = "baja") String baja,
			@RequestParam(name = "locali") String locali) {

		sesion.setAttribute("us", null);
		UsuarioVO p = new UsuarioVO(Integer.parseInt(id), Integer.parseInt(rol), email, name, ape1, ape2, direc, provi, locali, telef, dni, Boolean.parseBoolean(baja));
		sesion.setAttribute("us", p);
		
		
		return "html/actualizar_empleado.html";
	}

	@PostMapping("/gestClientes/actualizar")
	private String gestClientesActualiz(Model model, @ModelAttribute UsuarioVO us) {
		sCom.actualizarDatosUsuario(us);
		return "redirect:/administracion/gestClientes";
	}

	@PostMapping("/gestEmpleados/actualizar")
	private String gestUsuarioActualiz(Model model, @ModelAttribute UsuarioVO us) {
		sAdm.actualizarDatosUsuarioConRol(us);
		return "redirect:/administracion/gestClientes";
	}

	
	
	
	@PostMapping("/gestUsuarios/crear")
	private String gestUsuariosCrear(Model model, @ModelAttribute UsuarioVO us) {
		//GENERAR PASSWORD DE API
		String pass = generarPass();
		us.setClave(pass);
		us.setClave((String)(new StrongPasswordEncryptor()).encryptPassword(us.getClave()));
		if(sCom.insertarUsuario(us)==false) {
		}else {
		//ENVIAR PASS POR CORREO AL NUEVO USUARIO
		String[] destinatario = {us.getEmail()};
		curso.java.tienda.servicio.EnvioEmailsJavaXmail.enviarEmailJavaX("My Home, e-commerce Laura E.", "Bienvenid@ a My Home "+us.getNombre()+",<br/><br/>Usted ha sido registrad@ con esta dirección de correo en nuestra tienda, muchas gracias por elegirnos.<br/>Su contrase&ntilde;a inicial es: "+pass+". Recuerde cambiarla cuando inicie sesi&oacute;n por primera vez por seguridad.<br/><br/>¡No te quedes sin nuestros productos a un precio inmejorable!<br/><br/>Un saludo,<br/>Laura E.", destinatario, new String[] {""}, new String[] {""}, new ArrayList<String>(), true);
		}
		return "redirect:/administracion/gestClientes";
	}

	/**
	 * GENERAR PASS NUEVA CON API
	 * @return
	 */
	private String generarPass() {
		String pass = "";
		
		try {
			Password passR = new Gson().fromJson(getInputStreamFromAPIbyURL(new URL("https://makemeapassword.ligos.net/api/v1/passphrase/json?pc=1&wc=2&sp=n&maxCh=20")), Password.class);
			pass = passR.getPws().get(0);
		} catch (JsonSyntaxException | MalformedURLException e) {
			e.printStackTrace();
		}
		
		return pass;
	}

	/**
	 * OBTENER RESPUESTA DE UNA API ESECIFICADA POR PARÁMETRO
	 * 
	 * @param url
	 * @return String con la respuesta
	 * @throws MalformedURLException
	 */
	private static String getInputStreamFromAPIbyURL(URL url) throws MalformedURLException {
		String salida = "";
		try {
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");

			if (conn.getResponseCode() != 200) {
				throw new RuntimeException("Failed : HTTP error code : " + conn.getResponseCode());
			}
			BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));

			StringBuilder sb = new StringBuilder();
			int cp;
			while ((cp = br.read()) != -1) {
				sb.append((char) cp);
			}
			// ALMACENAMOS RESPUESTA SERVIDOR
			salida = sb.toString();

			conn.disconnect();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return salida;
	}
	
	@GetMapping("/gestClientes/crear")
	private String gestClienteCrear(Model model) {
		return "html/newCliente.html";
	}

	@GetMapping("/gestEmpleados/crear")
	private String gestEmpleadoCrear(Model model) {
		return "html/newEmpleado.html";
	}

	
	@PostMapping("/gestUsuarios/actualizarImg")
	private String gestUsuarioseditImagen(@RequestParam("file") MultipartFile file, Model model, HttpSession sesion) {
		String ruta = ServicioComun.getRuta("static/images/imagesUsers") + "/imagenUsuario"+((UsuarioVO)sesion.getAttribute("us")).getId()+".png";
		if(!file.isEmpty()) {
				File foto = new File(ruta);
				if(foto.exists()) {
					foto.delete();
				}
				try {
					Files.copy(file.getInputStream(), Paths.get(ruta));
				} catch (IOException e) {
					e.printStackTrace();
				}
		}
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
		}
		return "redirect:/administracion/gestClientes";
	}
	
	
	
	
	
	
	@GetMapping("/processPedidos")
	private String processPedidos(Model model, HttpSession sesion, @RequestParam(name = "accion", required = false, defaultValue = "n") String accion,  @RequestParam(name = "ped", required = false, defaultValue = "0") int id) {
		if(accion.equals("e")) {
			sCom.cambiarEstadoPedido(id, "enviado");
		}
		model.addAttribute("pedidos",sVis.recuperarPedidosUsuario("pendiente envio"));
		return "html/process_pedidos.html";
	}

	@GetMapping("/processCancelaciones")
	private String processCancelaciones(Model model, HttpSession sesion, @RequestParam(name = "accion", required = false, defaultValue = "n") String accion,  @RequestParam(name = "ped", required = false, defaultValue = "0") int id) {
		if(accion.equals("c")) {
			sCom.cambiarEstadoPedido(id, "cancelado");
		}
		model.addAttribute("pedidos",sVis.recuperarPedidosUsuario("pendiente cancelación"));
		return "html/process_cancelaciones.html";
	}

	

	@GetMapping("/importarProductos")
	private String importarProductos() {
		return "html/importacion_productos.html";
	}

	@PostMapping("/importarProductos")
	private String importarProductos(@RequestParam("file") MultipartFile file, Model model) {
		String ruta = ServicioComun.getRuta("static/archivos") + "/productos.xls";
		File fich = new File(ruta);
		if(!file.isEmpty()) {
				if(fich.exists()) {
					fich.delete();
				}
				try {
					Files.copy(file.getInputStream(), Paths.get(ruta));
				} catch (IOException e) {
					e.printStackTrace();
				}
				try {
					Thread.sleep(3000);
				} catch (Exception e) {
				}
				if(sAdm.importarProductos(fich)) {
					model.addAttribute("confirmacion", "importado");
				}else {
					model.addAttribute("confirmacion", "El archivo no tiene las columnas o valores válidos. Revise las condiciones");
				}
		}
		return "html/importacion_productos.html";
	}
	
	@GetMapping("/exportarProductos")
	private String exportarProductos(@RequestParam(name = "accion", required = false, defaultValue = "n") String accion) {
		if (accion.equals("e")) {
			ruta = ServicioComun.getRuta("static/archivos") + "/productosExportados.xls";
			File fich = new File(ruta);
			if (fich.exists()) {
				fich.delete();
			}
			sEmp.exportarProductos(fich);
			
			// DESCARGAR EN CLIENTE
			return "redirect:/administracion/download";
		}

		return "html/exportacion_productos.html";
	}
	
	@GetMapping("/download")
	private ResponseEntity<Resource> descargarProductos() {
		Path path = Paths.get(ruta);
		Resource resource = null;
		try {
			resource = new UrlResource(path.toUri());
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		
		return ResponseEntity.ok().contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
				.body(resource);
	}
}
