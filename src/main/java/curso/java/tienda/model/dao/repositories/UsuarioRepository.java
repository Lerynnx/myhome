/**
 * 
 */
package curso.java.tienda.model.dao.repositories;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import curso.java.tienda.model.UsuarioVO;

/**
 * @author LauraE.
 *
 */
@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioVO, Integer>  {

	@Query(value = "SELECT * FROM `usuarios` WHERE email= :email AND baja=0", nativeQuery = true)
	public UsuarioVO getUsuarioLogin(String email);

	@Transactional
	@Modifying
	@Query(value = "INSERT INTO usuarios (id_rol ,email, clave, dni)" + "VALUES (?1, ?2, ?3, ?4)", nativeQuery = true)
	public int insertUsuarioRegistro(int rol, String email, String clave, String dni);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE usuarios SET email= ?1, nombre= ?2, apellido1= ?3, apellido2= ?4, direccion= ?5, provincia= ?6, localidad= ?7, telefono= ?8, dni= ?9, baja= ?10 WHERE id= ?11", nativeQuery = true)
	public int actualizarUsuario(String email, String nombre, String apellido1, String apellido2, String direccion, String provincia, String localidad, String telefono, String dni, boolean baja, int id);

	@Transactional
	@Modifying
	@Query(value = "UPDATE usuarios SET clave=?1 WHERE id=?2", nativeQuery = true)
	public int cambiarPassUsario(String clave, int id);

	@Query(value = "SELECT * FROM `usuarios` WHERE id_rol= :id_rol", nativeQuery = true)
	public ArrayList<UsuarioVO> getUsuariosPorRol(int id_rol);

	@Query(value = "SELECT * FROM `usuarios` WHERE id_rol=2 OR id_rol=4", nativeQuery = true)
	public ArrayList<UsuarioVO> getEmpleadosYAdmins();

	@Transactional
	@Modifying
	@Query(value = "UPDATE usuarios SET baja=?1 WHERE id=?2", nativeQuery = true)
	public int cambiarBajaUsuario(boolean rol, int id);

	@Transactional
	@Modifying
	@Query(value = "UPDATE usuarios SET email=?1, nombre=?2, apellido1=?3, apellido2=?4, direccion=?5, provincia=?6, localidad=?7, telefono=?8, dni=?9, baja=?10, id_rol=?11 WHERE id=?12", nativeQuery = true)
	public int actualizarUsuarioYRol(String email, String nombre, String apellido1, String apellido2, String direccion, String provincia, String localidad, String telefono, String dni, boolean baja, int id_rol, int id);

	@Transactional
	@Modifying
	@Query(value = "INSERT INTO `usuarios` (`email`, `nombre`, `apellido1`, `apellido2`, `direccion`, `provincia`, `localidad`, `telefono`, `dni`, `id_rol`, `clave`, `baja`) VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7, ?8, ?9, ?10, ?11, 0)", nativeQuery = true)
	public int insertarUsuarioEntero(String email, String nombre, String apellido1, String apellido2, String direccion, String provincia, String localidad, String telefono, String dni,int id_rol,String clave);
	
}
