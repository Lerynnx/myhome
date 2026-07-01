/**
 * 
 */
package curso.java.tienda.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpSession;

import org.apache.log4j.PropertyConfigurator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import curso.java.tienda.model.ProductoCarritoVO;
import curso.java.tienda.model.hilos.HiloEnviar;
import curso.java.tienda.servicio.Config;
import curso.java.tienda.servicio.ServicioComun;
import curso.java.tienda.servicio.ServicioEmpleado;
import curso.java.tienda.servicio.ServicioVistas;

/**
 * @author LauraE.
 *
 */
@Controller
@RequestMapping("")
public class ControllerCatalogo {
	public static int pagina = 2;
	public static int totalSave = 5;
	public static String palabra = "";
	public static int paginacion = 5;
	public static int catg = 0;
	public static double precioM = 9999999;
	public static String acceso = "";
	public static boolean volverPag1 = false;

	@Autowired private ServicioVistas sVis;
	@Autowired private ServicioComun sNav;
	@Autowired private ServicioEmpleado sEmp;
	
	public static ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
	
	@PostConstruct
	public void cargarDatos() {
		// CONFIGURAR log4j
		PropertyConfigurator.configure(ServicioComun.getRuta("properties/log4j.properties"));

		// CONFIGURAR ACCESO A bd
		Config.getInstance(ServicioComun.getRuta("properties/accesobd.properties"));
		acceso = Config.getParametro("acceso");
		if (!acceso.equals("jpa")) {
			// CONFIGURAR bd
			Config.getInstance(ServicioComun.getRuta("properties/bd.properties"));
		}

		// INICIAR HILO (DESCOMENTAR PARA QUE ARRANQUE)
//		if(!acceso.equals("jpa")) {
//			executor.execute(new HiloEnviar());
//		}else{
//		executor.execute(new Runnable() {
//			@Override
//			public void run() {
//
//				while (ServicioComun.bandera) {
//					try {
//						Thread.currentThread().sleep(60000);// UN MINUTO
//						sEmp.enviarPedidos();
//					} catch (InterruptedException e) {
//						System.out.println("Hilo parado forzosamente por la orden executor.shutdownNow");
//					}
//				}
//			}
//		});}

	}
	
	@GetMapping("")
	public String verCatalogo(HttpSession sesion,@RequestParam(name = "total", required = false, defaultValue = "5") String totalp,
			@RequestParam(name = "page", required = false, defaultValue = "-1") String pagep,
			@RequestParam(name = "select", required = false, defaultValue = "v") String selectp,
			@RequestParam(name = "op", required = false, defaultValue = "") String opp, 
			@RequestParam(name = "categ", required = false, defaultValue = "-1") String categ, 
			@RequestParam(name = "preciomax", required = false, defaultValue = "-1") String prec, 
			Model model) {

		if(volverPag1) {
			pagina=2;
			pagep="1";
			volverPag1=false;
		}
		
		if(!prec.equals("-1")) {
			precioM=Double.parseDouble(prec);
			pagina=2;
			pagep="1";
		}
		
		if(pagep.equals("-1")) {
			int i = pagina-1;
			pagep = String.valueOf(i);
		}
		
		if(categ.equals("-1")) {
		}else {
			palabra = "";
			catg = Integer.parseInt(categ);
			pagina=2;
			pagep="1";
		}
		
		ArrayList results =sVis.paginar(totalp, pagep, selectp, opp, String.valueOf(sesion.getAttribute("pagina")), catg);
		
		model.addAttribute("lista", results.get(0));
		sesion.setAttribute("pagina", pagina);
		model.addAttribute("total", results.get(1));
		model.addAttribute("numPaginas", results.get(2));
		model.addAttribute("categorias", results.get(3));
		if(sesion.getAttribute("id_rol")==null) {
			sesion.setAttribute("id_rol", 3);
			sesion.setAttribute("carrito", new HashMap<Integer, ProductoCarritoVO>());
		}
		if(acceso.equals("jpa")) {
			sesion.setAttribute("nav",sNav.repoNav.getOpNav((int) sesion.getAttribute("id_rol")));
		}
		return "index";
	}
	
	//AÑADIR AL CARRITO
		@GetMapping("/add")
		public String addToCart(HttpSession sesion,@RequestParam(name="id") int id, @RequestParam(name="nombre", required = false) String nombre, @RequestParam(name="desc", required = false) String desc, @RequestParam(name="img", required = false) String img, @RequestParam(name="aviable") int aviable, @RequestParam(name="precio", required = false) Double precio, @RequestParam(name="cantidad") double cantidadR, Model model) {
			int cantidad = (int) cantidadR;
			if(id>0) {
				HashMap<Integer, ProductoCarritoVO> carrito = new HashMap<Integer, ProductoCarritoVO>();
				carrito = (HashMap<Integer, ProductoCarritoVO>) sesion.getAttribute("carrito");
				if (carrito.get(id) != null) {
					// AUMENTAR CANTIDAD COMPROBANDO ANTES QUE SEA POSIBLE
					if(cantidad<=0) {
					}else {
					if (aviable >= carrito.get(id).getCantidad() + cantidad) {
						carrito.get(id).setCantidad(carrito.get(id).getCantidad() + cantidad);
					}else {
						carrito.get(id).setCantidad(aviable);
					}}
					if(desc==null) {
						return "/html/carrito";
					}
				} else {
					// ADD NUEVO PRODUCTO
					if(cantidad<=0) {
					}else {
					if (aviable >= cantidad) {
						carrito.put(id, new ProductoCarritoVO(id, nombre, desc, precio, aviable, cantidad, img));
					}else {
						carrito.put(id, new ProductoCarritoVO(id, nombre, desc, precio, aviable, aviable, img));
					}
					}
				}
			}
			ArrayList results =sVis.paginar("5", String.valueOf(((int)sesion.getAttribute("pagina")-1)), "v", "", String.valueOf(sesion.getAttribute("pagina")), catg);
			
			model.addAttribute("lista", results.get(0));
			sesion.setAttribute("pagina", pagina);
			model.addAttribute("total", results.get(1));
			model.addAttribute("numPaginas", results.get(2));
			model.addAttribute("categorias", results.get(3));
			if(sesion.getAttribute("id_rol")==null) {
				sesion.setAttribute("id_rol", 3);
				sesion.setAttribute("carrito", new HashMap<Integer, ProductoCarritoVO>());
			}
			return "index";
		}
		

		@GetMapping("/detalle_producto")
		public String verProducto(HttpSession sesion, @RequestParam(name = "id") int id, @RequestParam(name = "desc") String desc,
				@RequestParam(name = "nombre") String nombre, @RequestParam(name = "img") String img,
				@RequestParam(name = "precio") Double precio, @RequestParam(name = "stock") int stock,
				Model model) {

			model.addAttribute("id", id);
			model.addAttribute("desc", desc);
			model.addAttribute("nombre", nombre);
			model.addAttribute("precio", precio);
			model.addAttribute("stock", stock);
			model.addAttribute("img", img);
			
			return "html/detalle_producto";
		}

		@GetMapping("/err")
		public String error() {
			return "html/err";
		}

		@GetMapping("/palabra")
		public String palabra(HttpSession sesion, @RequestParam(name = "palabra", required = false, defaultValue = "") String palab,
				Model model) {
			if(palab!="") {
				palabra = palab.replaceAll(" ", "%");
			}
			volverPag1=true;
			return "redirect:/";
		}

		@GetMapping("/palabraDel")
		public String palabraDel(HttpSession sesion, Model model) {
			palabra="";
			volverPag1=true;
			return "redirect:/";
		}
		
		@GetMapping("/precioDel")
		public String precioDel(HttpSession sesion, Model model) {
			precioM=9999999;
			volverPag1=true;
			return "redirect:/";
		}
}
