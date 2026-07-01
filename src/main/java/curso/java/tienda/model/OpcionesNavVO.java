/**
 * 
 */
package curso.java.tienda.model;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author LauraE.
 *
 */
@Data @AllArgsConstructor @NoArgsConstructor
@Table(name="opciones_menu")
@Entity
public class OpcionesNavVO {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private int id_rol;
	private String nombre_opcion;
	private String url_opcion;
}
