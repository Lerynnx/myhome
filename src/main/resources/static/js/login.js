/**
 * 
 */
 
function validarCampos(){
	//VALIDAR QUE NO HAY NADA VACÍO
	var email = document.getElementById("email");
	var clave = document.getElementById("clave");

	if (email.value == "" || clave.value == "") {
		alert("Email y contraseña son obligatorios para iniciar sesión.");
		return false;
	} else {
		//PREVENIR ATAQUES SQL O HTML INJECTION
		if (email.value.indexOf('"') > -1 || email.value.indexOf("'") > -1 || email.value.indexOf("<") > -1 || email.value.indexOf("*") > -1 || clave.value.indexOf("*") > -1 || email.value.indexOf(">") > -1 || clave.value.indexOf('"') > -1 || clave.value.indexOf("'") > -1 || clave.value.indexOf("<") > -1 || clave.value.indexOf(">") > -1) {
			alert("Email y/o contraseña contienen caracteres extraños.");
			return false;
		} else {
			return true;
		}
	}
}