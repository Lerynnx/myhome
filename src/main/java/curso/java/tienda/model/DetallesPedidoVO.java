/**
 * 
 */
package curso.java.tienda.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author LauraE.
 *
 */
@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "detalles_pedido")
public class DetallesPedidoVO {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private int id_pedido;

	private int id_producto;
	
	private float precio_unidad;
	private int unidades;
	private float impuesto;
	private double total;
	//@JsonInclude()
	@Transient
	private ProductoVO producto;//SE IGNORARÁ ESTE ATRIBUTO EN DAO
	
	/**
	 * @param id_pedido
	 * @param id_producto
	 * @param precio_unidad
	 * @param unidades
	 * @param impuesto
	 * @param total
	 */
	public DetallesPedidoVO(int id_pedido, int id_producto, float precio_unidad, int unidades, float impuesto,
			double total) {
		super();
		this.id_pedido = id_pedido;
		this.id_producto = id_producto;
		this.precio_unidad = precio_unidad;
		this.unidades = unidades;
		this.impuesto = impuesto;
		this.total = total;
	}
}
