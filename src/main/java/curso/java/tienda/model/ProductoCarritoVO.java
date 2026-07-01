/**
 * 
 */
package curso.java.tienda.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author LauraE.
 *
 */
@Data @AllArgsConstructor @NoArgsConstructor
public class ProductoCarritoVO {

	private int id;
	private String nombre;
	private String descripcion;
	private double precio;
	private int aviable;
	private int cantidad;
	private String imagen;
	
}
