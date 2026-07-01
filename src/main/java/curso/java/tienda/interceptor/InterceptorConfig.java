/**
 * CONFIGURAR URL QUE CONTROLA CADA INTERCEPTOR
 */
package curso.java.tienda.interceptor;

import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.context.annotation.Configuration;

/**
 * @author LauraE.
 *
 */
@Configuration
public class InterceptorConfig implements WebMvcConfigurer {

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		
		registry.addInterceptor(new InterceptorMenus())
		.addPathPatterns("/")
		.addPathPatterns("/login")
		.addPathPatterns("/perfil");
		
		registry.addInterceptor(new InterceptorAnonimo())
		.addPathPatterns("/")//ANONIMO Y CLIENTE
		.addPathPatterns("/carrito");//ANONIMO Y CLIENTE
		
		registry.addInterceptor(new InterceptorCEA())
		.addPathPatterns("/perfil")//CLIENTE, EMPLEADO, ADMIN
		.addPathPatterns("/perfil/*");//CLIENTE, EMPLEADO, ADMIN
		
		registry.addInterceptor(new InterceptorCliente())
		.addPathPatterns("/pedidos")//CLIENTE
		.addPathPatterns("/pedidos/*");//CLIENTE
		
		registry.addInterceptor(new InterceptorEmpleado())
		.addPathPatterns("/administracion/gestProductos")//EMPLEADO Y ADMIN
		.addPathPatterns("/administracion/gestProductos/*")//EMPLEADO Y ADMIN
		.addPathPatterns("/administracion/gestClientes")//EMPLEADO Y ADMIN
		.addPathPatterns("/administracion/gestClientes/*")//EMPLEADO Y ADMIN
		.addPathPatterns("/administracion/exportarProductos")//EMPLEADO Y ADMIN
		.addPathPatterns("/administracion/exportarProductos/*")//EMPLEADO Y ADMIN
		.addPathPatterns("/administracion/processPedidos")//EMPLEADO Y ADMIN
		.addPathPatterns("/administracion/processPedidos/*");//EMPLEADO Y ADMIN
		
		registry.addInterceptor(new InterceptorAdmin())
		.addPathPatterns("/administracion/gestEmpleados")//ADMIN
		.addPathPatterns("/administracion/gestEmpleados/*")//ADMIN
		.addPathPatterns("/administracion/processCancelaciones")//ADMIN
		.addPathPatterns("/administracion/processCancelaciones/*")//ADMIN
		.addPathPatterns("/administracion/importarProductos")//ADMIN
		.addPathPatterns("/administracion/importarProductos/*");//ADMIN
	}
}
