/**
 * 
 */
package curso.java.tienda.model;

import java.sql.Date;
import java.sql.Timestamp;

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
@Entity
@Table(name = "productos")
public class ProductoVO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private int id_categoria;
	private String nombre;
	private String descripcion;
	private double precio;
	private int stock;
	private Timestamp fecha_alta;
	private float impuesto;
	private String imagen;
	private boolean baja;
	
	/**
	 * @param id
	 * @param id_categoria
	 * @param nombre
	 * @param descripcion
	 * @param precio
	 * @param stock
	 * @param imagen
	 */
	public ProductoVO(int id, int id_categoria, String nombre, String descripcion, double precio, int stock,
			String imagen) {
		super();
		this.id = id;
		this.id_categoria = id_categoria;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.stock = stock;
		this.imagen = imagen;
	}

	/**
	 * @param id
	 * @param id_categoria
	 * @param nombre
	 * @param descripcion
	 * @param precio
	 * @param stock
	 * @param fecha_baja
	 * @param impuesto
	 * @param imagen
	 */
	public ProductoVO(int id, int id_categoria, String nombre, String descripcion, double precio, int stock,
			float impuesto, String imagen) {
		super();
		this.id = id;
		this.id_categoria = id_categoria;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.stock = stock;
		this.impuesto = impuesto;
		this.imagen = imagen;
	}

}
