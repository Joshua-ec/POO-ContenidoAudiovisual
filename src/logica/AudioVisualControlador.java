package logica;

import modelo.ContenidoAudiovisual;
import java.util.List;

/* * Este es el intermediario (Controlador) entre la pantalla y los datos.
 * Maneja las listas y le pide al manejador de archivos que cargue o guarde la informacion.
 */
public class AudioVisualControlador{
    private List<ContenidoAudiovisual> inventario;
    private ManejadorArchivosCSV manejadorArchivos;
    private final String rutaArchivo = "inventario.csv";

 // Al recibir la interfaz por el constructor, evitamos acoplar el codigo a un solo tipo de archivo
    public AudioVisualControlador(ManejadorArchivosCSV manejadorArchivos) {
        this.manejadorArchivos = manejadorArchivos;
        this.inventario = manejadorArchivos.cargarContenidos(rutaArchivo);
    }

    public void agregarContenido(ContenidoAudiovisual contenido) {
        inventario.add(contenido);
    }

    public List<ContenidoAudiovisual> getInventario() {
        return inventario;
    }

    public void guardarDatos() {
        manejadorArchivos.guardarContenidos(inventario, rutaArchivo);
    }
}