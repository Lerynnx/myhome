/**
 * 
 */
package curso.java.tienda.servicio;

import java.util.ArrayList;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

/**
 * @author LauraE.
 *
 */
public class EnvioEmailsJavaXmail {
	
	/**
	 *CONSTRUCTOR PARA HACER TEST JUNIT
	 */
	public EnvioEmailsJavaXmail() {
		super();
	}
	
	/**
	 * MÉTODO PARA ENVIAR EMAILS
	 * @param titulo
	 * @param contenido
	 * @param lisataTO
	 * @param lisataCC
	 * @param lisataCCO
	 * @param listaArchivos
	 * @param esHTML
	 */
	public static void enviarEmailJavaX(String titulo, String contenido, String[] lisataTO, String[] lisataCC,String[] lisataCCO,ArrayList<String> listaArchivos, boolean esHTML) {
		// CREAR SESIÓN
		Session sesion = crearSesion();

		if (!listaArchivos.isEmpty()) {
			// SI HAY ARCHIVOS ADJUNTOS
			try {
				MimeMultipart multiParte = new MimeMultipart();

				BodyPart texto = new MimeBodyPart();
				if (!esHTML) {
					// TEXTO PLANO
					texto.setContent(contenido, "text/plain");
				} else {
					// TEXTO HTML
					String html1 = "<html><head></head><body><div class=\"content\">";
					String html2 = "</div></body></html>";

					String[] content = contenido.split("\n");

					for (String linea : content) {
						html1 += "<p>" + linea + "</p>";
					}

					html1 += html2;


				// MENSAJE HTML CON IMAGEN INCRUSTADA
				String linkEjemplo = "https://1.bp.blogspot.com/-3yS45vdbF4I/VlvhyIpHryI/AAAAAAAAAPQ/z9OffkswrIg/s1600/download.jpg";
				texto.setContent("<html><head></head><body><a href=\"http://localhost:8080\"><img src=\"" + linkEjemplo + "\"></a><div class=\"content\">" + html1+ "</div></body></html>", "text/html");

				}

				multiParte.addBodyPart(texto);

				for (String ruta : listaArchivos) {
					BodyPart adjunto = new MimeBodyPart();
					adjunto.setDataHandler(new DataHandler(new FileDataSource(ruta)));
					// SELECCIONAR SOLO EL NOMBRE DEL ARCHIVO
					String[] nombreArchivo = ruta.split("\\\\");
					adjunto.setFileName(nombreArchivo[nombreArchivo.length - 1]);

					multiParte.addBodyPart(adjunto);
				}

				MimeMessage msg = new MimeMessage(sesion);

				// REMITENTE
				msg.setFrom(new InternetAddress("cuentadepruebaslec@gmail.com"));

				// RECEPTOR
				// VER SI HAY VARIOS RECEPTORES Y TIPO DE ENVÍO
				if (lisataTO[0].contains("@")) {
					for (String mail : lisataTO) {
						msg.addRecipients(Message.RecipientType.TO,new InternetAddress[] { new InternetAddress(mail) });
					}
				}
				if (lisataCC[0].contains("@")) {
					for (String mail : lisataCC) {
						msg.addRecipients(Message.RecipientType.CC,new InternetAddress[] { new InternetAddress(mail) });
					}
				}
				if (lisataCCO[0].contains("@")) {
					for (String mail : lisataCCO) {
						msg.addRecipients(Message.RecipientType.BCC,new InternetAddress[] { new InternetAddress(mail) });
					}
				}

				// TITULO MENSAJE
				msg.setSubject(titulo);

				// METER CONTENIDO Y ADJUNTOS EN EL MENSAJE
				msg.setContent(multiParte);

				// ENVIAR MENSAJE
				Transport.send(msg);

			} catch (MessagingException e) {
				e.printStackTrace();
			}

		} else {
			// SI NO HAY ARCHIVOS ADJUNTOS
			// MENSAJE
			Message msg = new MimeMessage(sesion);

			try {
				// NOMBRE EMISOR
				msg.setFrom(new InternetAddress("cuentadepruebaslec@gmail.com"));

				// RECEPTOR
				// VER SI HAY VARIOS RECEPTORES Y TIPO DE ENVÍO
				if (lisataTO[0].contains("@")) {
					for (String mail : lisataTO) {
						msg.addRecipients(Message.RecipientType.TO,new InternetAddress[] { new InternetAddress(mail) });
					}
				}
				if (lisataCC[0].contains("@")) {
					for (String mail : lisataCC) {
						msg.addRecipients(Message.RecipientType.CC,new InternetAddress[] { new InternetAddress(mail) });
					}
				}
				if (lisataCCO[0].contains("@")) {
					for (String mail : lisataCCO) {
						msg.addRecipients(Message.RecipientType.BCC,new InternetAddress[] { new InternetAddress(mail) });
					}
				}

				// METER TITULO Y CUERPO DEFINIDOS ANTERIORMENTE
				msg.setSubject(titulo);

				// ESTABLECER CONTENIDO
				if (!esHTML) {
					// TEXTO PLANO
					msg.setContent(contenido, "text/plain");
				} else {
					// TEXTO HTML
					String html1 = "<html><head></head><body><div class=\"content\">";
					String html2 = "</div></body></html>";

					String[] content = contenido.split("\n");

					for (String linea : content) {
						html1 += "<p>" + linea + "</p>";
					}

					html1 += html2;

					// MENSAJE HTML CON IMAGEN INCRUSTADA
					String linkEjemplo = "https://1.bp.blogspot.com/-3yS45vdbF4I/VlvhyIpHryI/AAAAAAAAAPQ/z9OffkswrIg/s1600/download.jpg";
					msg.setContent("<html><head></head><body><a href=\"http://localhost:8080\"><img src=\"" + linkEjemplo + "\"></a><div class=\"content\">" + html1+ "</div></body></html>", "text/html");

				}

				// ENVIAR MENSAJE
				Transport.send(msg);

			} catch (AddressException e) {
				e.printStackTrace();
			} catch (MessagingException e) {
				e.printStackTrace();
			}

		}

	}
	
	/**
	 * MÉTODO PARA CREAR UNA SESIÓN Y PODER ENVIAR UN MENSAJE
	 * @return
	 */
	private static Session crearSesion() {
		// HOST
		String smtpServer = "smtp.gmail.com";
		String smtpPort = "587";

		// DATOS PARA LAS PROPIEDADES
		//EL CORREO PODRÍA CAMBIARSE A UN CORREO ESPECIFICO QUE QUIERA LA EMPRESA PARA HACER ESTE TIPO DE OPERACIONES AUTOMATICAS
		final String user = "cuentadepruebaslec@gmail.com";
		final String pass = "passFalsa";

		// PROPIEDADES
		Properties propiedadesSMTP = new Properties();

		// PARES CLAVE VALOR
		propiedadesSMTP.setProperty("mail.smtp.host", smtpServer);
		propiedadesSMTP.setProperty("mail.smtp.port", smtpPort);
		propiedadesSMTP.setProperty("mail.smtp.user", user);
		propiedadesSMTP.setProperty("mail.smtp.pass", pass);
		propiedadesSMTP.setProperty("mail.smtp.ssl", Boolean.TRUE.toString());
		propiedadesSMTP.setProperty("mail.smtp.auth", Boolean.TRUE.toString());
		propiedadesSMTP.setProperty("mail.smtp.starttls.enable", Boolean.TRUE.toString());
		propiedadesSMTP.put("mail.debug", Boolean.FALSE.toString());

		// CREAR SESIÓN
		Session sesion = Session.getDefaultInstance(propiedadesSMTP, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(user, pass);
			}
		});
		return sesion;
	}
}
