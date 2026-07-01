/**
 * INTERCEPTOR QUE SOLO PERMITE ACCEDER A USUARIOS CLIENTE, EMPLEADO Y ADMIN
 */
package curso.java.tienda.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * @author LauraE.
 *
 */
@Component
public class InterceptorCEA implements HandlerInterceptor {
    @Override 
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception { 

    	if(request.getSession().getAttribute("id_rol")!=null && (int)request.getSession().getAttribute("id_rol")!=3) {
    		return true;
    	}
    	response.sendRedirect(request.getContextPath() + "/login");
    	
    	return false;
    }
}
