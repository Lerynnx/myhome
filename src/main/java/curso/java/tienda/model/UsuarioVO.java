/**
 * 
 */
package curso.java.tienda.model;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map.Entry;

import javax.validation.constraints.NotBlank;

import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.Email;

import curso.java.tienda.controller.ControllerCatalogo;
import curso.java.tienda.model.dao.DetallesPedidoDAO;
import curso.java.tienda.model.dao.PedidosDAO;
import curso.java.tienda.model.dao.ProductoDAO;
import curso.java.tienda.model.dao.repositories.DetallesPedidoRepository;
import curso.java.tienda.model.dao.repositories.PedidosRepository;
import curso.java.tienda.model.dao.repositories.ProductoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author LauraE.
 *
 */
@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "usuarios")
public final class UsuarioVO {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private int id_rol;
	@NotBlank(message="El email es obligatorio.")
	@Email(message="Formato de email erroneo.")
	private String email;
	@NotBlank(message="La clave es obligatoria.")
	private String clave;
	private String nombre;
	private String apellido1;
	private String apellido2;
	private String direccion;
	private String provincia;
	private String localidad;
	private String telefono;
	private String dni;
	private boolean baja;
	//@JsonInclude()
	@Transient
	private LinkedList<ProductoVO> carrito;//SE IGNORARÁ ESTE ATRIBUTO EN DAO

	
	/**
	 * @param nombre
	 * @param pass
	 */
	public UsuarioVO(String email, String clave) {
		super();
		this.email = email;
		this.clave = clave;
		this.carrito = new LinkedList<ProductoVO>();
	}
	
	/**
	 * @param id_rol
	 * @param email
	 * @param clave
	 * @param dni
	 */
	public UsuarioVO(int id_rol, String email, String clave, String dni) {
		super();
		this.id_rol = id_rol;
		this.email = email;
		this.clave = clave;
		this.dni = dni;
	}

	
	/**
	 * 
	 * @param id
	 * @param id_rol
	 * @param email
	 * @param clave
	 * @param nombre
	 * @param apellido1
	 * @param apellido2
	 * @param direccion
	 * @param provincia
	 * @param localidad
	 * @param telefono
	 * @param dni
	 * @param baja
	 */
	public UsuarioVO(int id, int id_rol,
			@NotBlank(message = "El email es obligatorio.") @Email(message = "Formato de email erroneo.") String email,
			@NotBlank(message = "La clave es obligatoria.") String clave, String nombre, String apellido1,
			String apellido2, String direccion, String provincia, String localidad, String telefono, String dni,
			boolean baja) {
		super();
		this.id = id;
		this.id_rol = id_rol;
		this.email = email;
		this.clave = clave;
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.direccion = direccion;
		this.provincia = provincia;
		this.localidad = localidad;
		this.telefono = telefono;
		this.dni = dni;
		this.baja = baja;
	}
	
	/**
	 * @param email
	 */
	public UsuarioVO(String email) {
		super();
		this.email = email;
	}


	/**
	 * @param id
	 * @param id_rol
	 * @param email
	 * @param nombre
	 * @param apellido1
	 * @param apellido2
	 * @param direccion
	 * @param provincia
	 * @param localidad
	 * @param telefono
	 * @param dni
	 */
	public UsuarioVO(int id, int id_rol,
			@NotBlank(message = "El email es obligatorio.") @Email(message = "Formato de email erroneo.") String email,
			String nombre, String apellido1, String apellido2, String direccion, String provincia, String localidad,
			String telefono, String dni) {
		super();
		this.id = id;
		this.id_rol = id_rol;
		this.email = email;
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.direccion = direccion;
		this.provincia = provincia;
		this.localidad = localidad;
		this.telefono = telefono;
		this.dni = dni;
	}

	/**
	 * @param id
	 * @param id_rol
	 * @param email
	 * @param nombre
	 * @param apellido1
	 * @param apellido2
	 * @param direccion
	 * @param provincia
	 * @param localidad
	 * @param telefono
	 * @param dni
	 * @param baja
	 */
	public UsuarioVO(int id, int id_rol,
			@NotBlank(message = "El email es obligatorio.") @Email(message = "Formato de email erroneo.") String email,
			String nombre, String apellido1, String apellido2, String direccion, String provincia, String localidad,
			String telefono, String dni, boolean baja) {
		super();
		this.id = id;
		this.id_rol = id_rol;
		this.email = email;
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.direccion = direccion;
		this.provincia = provincia;
		this.localidad = localidad;
		this.telefono = telefono;
		this.dni = dni;
		this.baja = baja;
	}

}
