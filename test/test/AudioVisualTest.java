package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import modelo.*;
import logica.AudioVisualControlador;
import logica.ManejadorArchivosCSV;

/**
 * Suite de pruebas unitarias para validar que todos los componentes
 * del sistema audiovisual funcionen de forma correcta.
 */
public class AudioVisualTest {
    private AudioVisualControlador controlador;

    /**
     * Limpia e inicializa el controlador antes de cada prueba
     * para que un test no altere los resultados del otro.
     */
    @BeforeEach
    public void setUp() {
        controlador = new AudioVisualControlador(new ManejadorArchivosCSV());
    }

    /**
     * PRUEBA 1 (Caso Normal): Verifica que se puedan agregar peliculas
     * y que el tamaño del inventario aumente como debe.
     */
    @Test
    public void testAgregarPeliculaYActores() {
        int tamanoInicial = controlador.getInventario().size();
        Pelicula peli = new Pelicula("Inception", 148, "Sci-Fi", "Warner Bros");
        peli.agregarActor(new Actor("Leonardo DiCaprio", "Estadounidense"));
        
        controlador.agregarContenido(peli);
        
        assertEquals(tamanoInicial + 1, controlador.getInventario().size());
        assertEquals("Inception", controlador.getInventario().get(controlador.getInventario().size() - 1).getTitulo());
    }

    /**
     * PRUEBA 2 (Caso Normal): Valida la relacion de composicion.
     * Asegura que las temporadas se guarden correctamente dentro de una serie.
     */
    @Test
    public void testAgregarSerieYTemporadas() {
        SerieDeTV serie = new SerieDeTV("Breaking Bad", 49, "Drama");
        serie.añadirTemporada(1, 7);
        serie.añadirTemporada(2, 13);
        
        assertEquals(2, serie.getListaTemporadas().size());
        assertEquals(7, serie.getListaTemporadas().get(0).getEpisodios());
    }

    /**
     * PRUEBA 3 (Caso Normal): Valida la relacion de asociacion.
     * Verifica que un documental pueda tener asignado un investigador correctamente.
     */
    @Test
    public void testDocumentalConInvestigador() {
        Documental doc = new Documental("Cosmos", 45, "Ciencia", "El Universo");
        Investigador inv = new Investigador("Carl Sagan", "Astrofisico");
        
        doc.setInvestigador(inv);
        
        assertNotNull(doc.getInvestigador());
        assertEquals("Carl Sagan", doc.getInvestigador().getNombre());
    }

    /**
     * PRUEBA 4 (Caso Limite): Verifica el comportamiento de los directos de Twitch.
     * Asegura que los espectadores se actualicen bien a partir de cero.
     */
    @Test
    public void testActualizarEspectadoresTwitch() {
        DirectoDeTwitch directo = new DirectoDeTwitch("Torneo Valorant", 180, "E-sports", "Twitch");
        
        // Empieza en cero espectadores por defecto
        assertEquals(0, directo.getEspectadoresActuales());
        
        // Cambiamos a un numero limite alto de espectadores
        directo.actualizarEspectadores(50000);
        assertEquals(50000, directo.getEspectadoresActuales());
    }

    /**
     * PRUEBA 5 (Caso Limite): Valida que los atributos especificos del Podcast
     * se asignen y recuperen de forma exacta sin perder informacion.
     */
    @Test
    public void testDatosEspecificosPodcast() {
        Podcast pod = new Podcast("Tech Talk", 30, "Tecnologia", "Ing. Jhonny", 15);
        
        assertEquals("Tech Talk", pod.getTitulo());
        assertEquals("Ing. Jhonny", pod.getAnfitrion());
        assertEquals(15, pod.getNumeroEpisodio());
    }

    /**
     * PRUEBA 6 (Caso Excepcional): Asegura que el sistema de persistencia
     * nunca devuelva una lista nula que pueda tumbar la aplicacion al arrancar.
     */
    @Test
    public void testPersistenciaVaciaNoNula() {
        assertNotNull(controlador.getInventario());
    }
}