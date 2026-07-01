/**
 * 
 */
package curso.java.tienda.model;

import java.sql.Timestamp;
import java.util.LinkedList;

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
@Table(name="pedidos")
@Entity
public class PedidosVO {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private int id_usuario;
	private Timestamp fecha;
	private String metodo_pago;
	private String estado;
	private String num_factura;
	private double total;
	//@JsonInclude()
	@Transient
	LinkedList<DetallesPedidoVO> listaLineas;//SE IGNORARÁ ESTE ATRIBUTO EN DAO

	@Override
	public String toString() {
		return "PedidosVO [id=" + id + ", id_usuario=" + id_usuario + ", fecha=" + fecha + ", metodo_pago="
				+ metodo_pago + ", estado=" + estado + ", num_factura=" + num_factura + ", total=" + total
				+ "]";
	}

	public PedidosVO(int id_usuario, Timestamp fecha, String metodo_pago, String estado, String num_factura,
			double total) {
		super();
		this.id_usuario = id_usuario;
		this.fecha = fecha;
		this.metodo_pago = metodo_pago;
		this.estado = estado;
		this.num_factura = num_factura;
		this.total = total;
	}
}
