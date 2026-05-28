package principal;

import logica.AudioVisualControlador;
import logica.ManejadorArchivosCSV;
import modelo.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Gestion Audiovisual UPS ---");

        AudioVisualControlador controlador = new AudioVisualControlador(new ManejadorArchivosCSV());

        if (controlador.getInventario().isEmpty()) {
            System.out.println("El archivo CSV no existe o esta vacio. Inicializando datos de prueba...");

            Pelicula peli = new Pelicula("Interstellar", 169, "Sci-Fi", "Paramount Pictures");
            peli.agregarActor(new Actor("Matthew McConaughey", "Estadounidense"));
            peli.agregarActor(new Actor("Anne Hathaway", "Estadounidense"));
            controlador.agregarContenido(peli);

            SerieDeTV serie = new SerieDeTV("Succession", 60, "Drama");
            serie.añadirTemporada(1, 10);
            serie.añadirTemporada(2, 10);
            serie.añadirTemporada(3, 9);
            controlador.agregarContenido(serie);

            Documental doc = new Documental("Free Solo", 100, "Deporte", "Escalada en roca");
            doc.setInvestigador(new Investigador("Elizabeth Chai", "Documentalista Cinematografica"));
            controlador.agregarContenido(doc);

            DirectoDeTwitch directo = new DirectoDeTwitch("Torneo de Ajedrez Online", 120, "E-sports", "Twitch");
            directo.actualizarEspectadores(15400);
            controlador.agregarContenido(directo);

            Podcast episodioPod = new Podcast("Hablemos de Codigo", 45, "Tecnologia", "Marcos Perez", 102);
            controlador.agregarContenido(episodioPod);

            controlador.guardarDatos();
            System.out.println("Datos de prueba guardados exitosamente en 'inventario.csv'.\n");
        } else {
            System.out.println("Datos cargados correctamente desde el archivo CSV.\n");
        }

        System.out.println("=== MOSTRANDO INVENTARIO AUDIOVISUAL ===");
        for (ContenidoAudiovisual item : controlador.getInventario()) {
            item.mostrarDetalles();
        }
    }
}