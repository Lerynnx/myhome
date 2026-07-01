/**
 * 
 */
 function addCantidad(id){
	var element = document.getElementById("add"+id);
	var cantidad = document.getElementById("canti"+id);
	element.href += "&cantidad="+cantidad.value;
}