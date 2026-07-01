/**
 * INTERCEPTOR PARA CARGAR LAS OPCIONES DE NAVEGACIÓN EN FUNCION DEL ROL DEL USUARIO QUE ESTA NAVEGANDO
 */
package curso.java.tienda.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import curso.java.tienda.controller.ControllerCatalogo;
import curso.java.tienda.servicio.ServicioComun;

/**
 * @author LauraE.
 *
 */
@Component
public class InterceptorMenus implements HandlerInterceptor {
	public static ServicioComun sCom = new ServicioComun();

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		if (!ControllerCatalogo.acceso.equals("jpa")) {
			if (request.getSession().getAttribute("id_rol") == null) {
				// CARGAR MENU ANONIMO POR DEFECTO
				sCom.cargarNav(3);
				request.getSession().setAttribute("nav", sCom.opcionesMenu);
				return true;
			} else if ((int) request.getSession().getAttribute("id_rol") == 3) {
				// CARGAR MENU ANONIMO
				sCom.cargarNav(3);
				request.getSession().setAttribute("nav", sCom.opcionesMenu);
				return true;
			} else if ((int) request.getSession().getAttribute("id_rol") == 1) {
				// CARGAR MENU CLIENTE
				sCom.cargarNav(1);
				request.getSession().setAttribute("nav", sCom.opcionesMenu);
				return true;
			} else if ((int) request.getSession().getAttribute("id_rol") == 2) {
				// CARGAR MENU EMPLEADO
				sCom.cargarNav(2);
				request.getSession().setAttribute("nav", sCom.opcionesMenu);
				return true;
			} else if ((int) request.getSession().getAttribute("id_rol") == 4) {
				// CARGAR MENU ADMIN
				sCom.cargarNav(4);
				request.getSession().setAttribute("nav", sCom.opcionesMenu);
				return true;
			}
		} else {
			return true;
		}
		response.sendRedirect(request.getContextPath() + "/err");
		return false;
	}
}
