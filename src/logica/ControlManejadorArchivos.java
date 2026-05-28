package logica;

import modelo.ContenidoAudiovisual;
import java.util.List;

/* * Esta interfaz define las acciones obligatorias para guardar y cargar datos y
 * nos sirve para separar la logica del programa de la forma en que guardamos los archivos,
 * haciendo que el codigo sea mas facil de mantener o cambiar en el futuro
 */
 
public interface ControlManejadorArchivos {
    
	// Guarda la lista completa de contenidos en el archivo
    void guardarContenidos(List<ContenidoAudiovisual> contenidos, String rutaArchivo);

   // Lee el archivo de texto y nos devuelve la lista con todos los contenidos cargados
    List<ContenidoAudiovisual> cargarContenidos(String rutaArchivo);
}