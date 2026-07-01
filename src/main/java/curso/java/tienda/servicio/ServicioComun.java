/**
 * 
 */
package curso.java.tienda.servicio;

import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;

import javax.servlet.http.Part;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

import curso.java.tienda.controller.ControllerCatalogo;
import curso.java.tienda.model.OpcionesNavVO;
import curso.java.tienda.model.UsuarioVO;
import curso.java.tienda.model.dao.OpcionesNavDAO;
import curso.java.tienda.model.dao.PedidosDAO;
import curso.java.tienda.model.dao.UsuarioDAO;
import curso.java.tienda.model.dao.repositories.NavRepository;
import curso.java.tienda.model.dao.repositories.PedidosRepository;
import curso.java.tienda.model.dao.repositories.UsuarioRepository;

/**
 * @author LauraE.
 *
 */
@Service
public class ServicioComun {

	public static ArrayList<OpcionesNavVO> opcionesMenu = new ArrayList<OpcionesNavVO>();
	public static boolean bandera = true;

	//REPOSITORIOS PARA JPA
	@Autowired
	public PedidosRepository repoPedido;
	
	@Autowired
	public UsuarioRepository repoUsuario;
	
	@Autowired
	public NavRepository repoNav;

	
	/**
	 * MÉTODO PARA PARAR EL HILO
	 */
	public static void pararHilo() {
		System.out.println("Matando hilos");
		bandera = false;
		ControllerCatalogo.executor.shutdown();
		// ControllerCatalogo.executor.shutdownNow();//PARAR POR LA FUERZA
		while (!ControllerCatalogo.executor.isTerminated());
	}

	/**
	 * OBTENER RUTA DE CUALQUIER RECURSO PASADO POR PARÁMETRO
	 * 
	 * @param recurso
	 * @return
	 */
	public static String getRuta(String recurso) {
		ClassLoader loader = Thread.currentThread().getContextClassLoader();
		URL appResourceURL = loader.getResource(recurso);
		String dbConfigFileRoute = appResourceURL.getPath();
		dbConfigFileRoute = dbConfigFileRoute.substring(1, dbConfigFileRoute.length());
		return dbConfigFileRoute; // "C:\\workspace-spring\\carpetaProyecto\\src\\main\\resources\\static\\img";
	}

	/**
	 * CAMBIAR ESTADO DE UN PEDIDO EN CONCRETO, PARA ELLO HAY QUE PASAR UN PARÁMETRO
	 * CON EL ID DEL PEDIDO Y OTRO CON EL ESTADO NUEVO
	 * 
	 * @param id
	 * @param estado
	 */
	public void cambiarEstadoPedido(int id, String estado) {
		if (id > 0) {
			if (ControllerCatalogo.acceso.equals("jpa")) {
				repoPedido.cambiarEstadoPedido(estado, id);
			} else {
				PedidosDAO.cambiarEstadoPedido(id, estado);
			}

		}
	}

	/**
	 * CARGAR OPCIONES DE NAVEGACIÓN
	 * 
	 * @param i
	 */
	public void cargarNav(int i) {
		opcionesMenu.clear();

		if (ControllerCatalogo.acceso.equals("jpa")) {
			opcionesMenu = repoNav.getOpNav(i);
		} else {
			opcionesMenu = OpcionesNavDAO.getOpciones(i);
		}

	}

	/**
	 * REGISTRAR NUEVO USUARIO CON LOS DATOS ESENCIALES (PASAR POR PARÁMETRO DATOS
	 * ESENCIALES DEL NUEVO USUARIO)
	 * 
	 * @param us
	 * @return
	 */
	public int validarRegistro(UsuarioVO us) {
		int correcto = 0;
		if (us != null) {

			try {
				if (ControllerCatalogo.acceso.equals("jpa")) {
					correcto = repoUsuario.insertUsuarioRegistro(us.getId_rol(), us.getEmail(),
							us.getClave(), us.getDni());
				} else {
					correcto = UsuarioDAO.registrarUsuario(us);
				}
			} catch (SQLIntegrityConstraintViolationException e) {
				// USUARIO REPETIDO
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return correcto;
	}

	/**
	 * ACTUALIZAR DATOS DE UN USUARIO, PASAR POR PARÁMETRO EL NUEVO USUARIO (EL ID
	 * DEBE SER EL ANTIGUO)
	 * 
	 * @param us
	 * @return
	 */
	public int actualizarDatosUsuario(UsuarioVO us) {
		int correcto = 0;
		if (us != null) {
			try {
				if (ControllerCatalogo.acceso.equals("jpa")) {
					correcto = repoUsuario.actualizarUsuario(us.getEmail(), us.getNombre(), us.getApellido1(),
							us.getApellido2(), us.getDireccion(), us.getProvincia(), us.getLocalidad(),
							us.getTelefono(), us.getDni(), us.isBaja(), us.getId());
					correcto = 1;
				} else {
					correcto = UsuarioDAO.actualizarUsuario(us);
				}
			} catch (SQLException e) {
				correcto = 0;
			}
		}

		return correcto;
	}

	/**
	 * CAMBIAR CONTRASEÑA DE UN USUARIO, PASAR NUEVA CONTRASEÑA ENCRIPTADA E ID DEL
	 * USUARIO
	 * 
	 * @param id
	 * @param encryptPassword
	 * @return
	 */
	public int cambiarPass(int id, String encryptPassword) {
		int correcto = 0;
		if (encryptPassword != null && id > 0) {
			if (ControllerCatalogo.acceso.equals("jpa")) {
				correcto = repoUsuario.cambiarPassUsario(encryptPassword, id);
			} else {
				try {
					correcto = UsuarioDAO.cambiarPass(id, encryptPassword);
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

		}

		return correcto;
	}

	/**
	 * INSERTAR NUEVO USUARIO, EL PARÁMETRO DEBE CONTENER LOS DATOS DEL NUEVO
	 * USUARIO
	 * 
	 * @param us
	 * @return 
	 */
	public boolean insertarUsuario(UsuarioVO us) {
		boolean confir = true;
		if (us != null) {
			if (ControllerCatalogo.acceso.equals("jpa")) {
				try {
					repoUsuario.insertarUsuarioEntero(us.getEmail(), us.getNombre(), us.getApellido1(),
							us.getApellido2(), us.getDireccion(), us.getProvincia(), us.getLocalidad(),
							us.getTelefono(), us.getDni(), us.getId_rol(), us.getClave());
				}catch (Exception e) {
					confir =  false;
				}
			} else {
				confir = UsuarioDAO.insertarUsuario(us);
			}
		}
		return confir;
	}

//	/**
//	 * OBTENER RUTA DE LA IMAGEN DEL USUARIO, PASAR EL ID DEL USUARIO Y LA RUTA RAÍZ DE LA IMAGEN
//	 * @param id
//	 * @param ruta
//	 * @return
//	 */
//	private String getRutaImgUsuario(int id, String ruta) {
//		File f = new File(ruta+"images\\imagesUsers\\imagenUsuario"+id+".png");
//		if(!f.exists()) {
//			return null;
//		}else {
//			return "images/imagesUsers/imagenUsuario"+id+".png";
//		}
//	}

	/**
	 * GUARDAR ARCHIVO (PART PASADO POR PARÁMETRO) EN UNA RUTA (PASADA POR
	 * PARÁMETRO) Y EL ID DEL USUSARIO AL QUE CORRESPONDE ESA IMAGEN
	 * 
	 * @param part
	 * @param pathUploads
	 * @param id
	 * @return
	 */
	public static String saveFile(Part part, File pathUploads, int id) {
		String pathAbsolute = "";

		try {
			// NOMBRE DEL ARCHIVO
			String fileName = "imagenUsuario" + id + ".png";

			// ARCHIVO EN SI
			InputStream input = part.getInputStream();

			if (input != null) {
				// Creamos un fichero con la ruta completa
				File file = new File(pathUploads, fileName);
				if (!file.exists()) {
					// copiamos el fichero a la ruta del proyecto
					Files.copy(input, file.toPath());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return pathAbsolute;
	}

	/**
	 * VALIDAR DATOS DE USUARIO
	 * 
	 * @param us
	 * @return
	 */
	public UsuarioVO validarLogin(UsuarioVO us) {
		UsuarioVO user = null;
		if (us != null) {
			if (ControllerCatalogo.acceso.equals("jpa")) {
				user = repoUsuario.getUsuarioLogin(us.getEmail());
			} else {
				try {
					user = UsuarioDAO.buscarUsuario(us);
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

		}
		return user;
	}

}
