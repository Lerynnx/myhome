/**
 * INTERCEPTOR QUE SOLO PERMITE ACCESO AL USUARIO CLIENTE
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
public class InterceptorCliente implements HandlerInterceptor {
    @Override 
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception { 

    	if(request.getSession().getAttribute("id_rol")!=null && (int)request.getSession().getAttribute("id_rol")==1) {
    		return true;
    	}
    	response.sendRedirect(request.getContextPath() + "/login");
    	
    	return false;
    }
}
