package logica;

import modelo.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* * Esta clase se encarga de convertir nuestros objetos de Java a lineas de texto CSV
 * y viceversa
 *  Divide el trabajo en metodos pequenos para que el codigo sea legible
 */
public class ManejadorArchivosCSV implements ControlManejadorArchivos {

    @Override
    public void guardarContenidos(List<ContenidoAudiovisual> contenidos, String rutaArchivo) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (ContenidoAudiovisual c : contenidos) {
                String linea = procesarContenidoALinea(c);
                if (!linea.isEmpty()) {
                    bw.write(linea);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Error critico en la escritura del archivo CSV: " + e.getMessage());
        }
    }

 // Identifica que tipo de contenido es para saber como guardarlo correctamente
    private String procesarContenidoALinea(ContenidoAudiovisual c) {
        if (c instanceof Pelicula) return serializarPelicula((Pelicula) c);
        if (c instanceof SerieDeTV) return serializarSerie((SerieDeTV) c);
        if (c instanceof Documental) return serializarDocumental((Documental) c);
        if (c instanceof DirectoDeTwitch) return serializarTwitch((DirectoDeTwitch) c);
        if (c instanceof Podcast) return serializarPodcast((Podcast) c);
        return "";
    }

    private String serializarPelicula(Pelicula p) {
        StringBuilder sb = new StringBuilder();
        sb.append("PELICULA,").append(p.getTitulo()).append(",")
          .append(p.getDuracionEnMinutos()).append(",").append(p.getGenero()).append(",")
          .append(p.getEstudio());
        
     // Usamos el ';' y el '#' para meter la lista de actores dentro de la misma linea de la pelicula
        for (Actor a : p.getActores()) {
            sb.append(";").append(a.getNombre()).append("#").append(a.getNacionalidad());
        }
        return sb.toString();
    }

    private String serializarSerie(SerieDeTV s) {
        StringBuilder sb = new StringBuilder();
        sb.append("SERIE,").append(s.getTitulo()).append(",")
          .append(s.getDuracionEnMinutos()).append(",").append(s.getGenero());
        
     // Guardamos las temporadas pegadas al final usando los mismos separadores
        for (Temporada t : s.getListaTemporadas()) {
            sb.append(";").append(t.getNumero()).append("#").append(t.getEpisodios());
        }
        return sb.toString();
    }

    private String serializarDocumental(Documental d) {
        StringBuilder sb = new StringBuilder();
        sb.append("DOCUMENTAL,").append(d.getTitulo()).append(",")
          .append(d.getDuracionEnMinutos()).append(",").append(d.getGenero()).append(",")
          .append(d.getTema());
        
        if (d.getInvestigador() != null) {
            sb.append(",").append(d.getInvestigador().getNombre()).append(",")
              .append(d.getInvestigador().getEspecialidad());
        }
        return sb.toString();
    }

    private String serializarTwitch(DirectoDeTwitch dt) {
        return "TWITCH," + dt.getTitulo() + "," + dt.getDuracionEnMinutos() + "," +
               dt.getGenero() + "," + dt.getPlataforma() + "," + dt.getEspectadoresActuales();
    }

    private String serializarPodcast(Podcast pod) {
        return "PODCAST," + pod.getTitulo() + "," + pod.getDuracionEnMinutos() + "," +
               pod.getGenero() + "," + pod.getAnfitrion() + "," + pod.getNumeroEpisodio();
    }

    @Override
    public List<ContenidoAudiovisual> cargarContenidos(String rutaArchivo) {
        List<ContenidoAudiovisual> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                
                String[] partes = linea.split(",");
                ContenidoAudiovisual contenido = parsearLineaAContenido(partes);
                if (contenido != null) {
                    lista.add(contenido);
                }
            }
        } catch (IOException | RuntimeException e) {
            System.err.println("Error critico en el procesamiento o lectura del CSV: " + e.getMessage());
        }
        return lista;
    }

 // Revisa la primera palabra de la linea para saber que objeto debe construir
    private ContenidoAudiovisual parsearLineaAContenido(String[] partes) {
        try {
            String tipo = partes[0];
            switch (tipo) {
                case "PELICULA": return crearPeliculaDesdeDatos(partes);
                case "SERIE": return crearSerieDesdeDatos(partes);
                case "DOCUMENTAL": return crearDocumentalDesdeDatos(partes);
                case "TWITCH": return crearTwitchDesdeDatos(partes);
                case "PODCAST": return crearPodcastDesdeDatos(partes);
                default: return null;
            }
        } catch (Exception e) {
        	// Si una linea del archivo esta dañada, la ignora y continua con las demas sin romper el programa
            System.err.println("Registro omitido debido a inconsistencias de formato.");
            return null;
        }
    }

    private Pelicula crearPeliculaDesdeDatos(String[] partes) {
        String[] datosPeli = partes[4].split(";");
        Pelicula peli = new Pelicula(partes[1], Integer.parseInt(partes[2]), partes[3], datosPeli[0]);
        
     // Reconstruye la lista de actores leyendo los datos separados por '#'
        for (int i = 1; i < datosPeli.length; i++) {
            String[] datosActor = datosPeli[i].split("#");
            peli.agregarActor(new Actor(datosActor[0], datosActor[1]));
        }
        return peli;
    }

    private SerieDeTV crearSerieDesdeDatos(String[] partes) {
        String[] datosSerie = partes[3].split(";");
        SerieDeTV serie = new SerieDeTV(partes[1], Integer.parseInt(partes[2]), datosSerie[0]);
     // Reconstruye las temporadas de la serie
        for (int i = 1; i < datosSerie.length; i++) {
            String[] datosTemp = datosSerie[i].split("#");
            serie.añadirTemporada(Integer.parseInt(datosTemp[0]), Integer.parseInt(datosTemp[1]));
        }
        return serie;
    }

    private Documental crearDocumentalDesdeDatos(String[] partes) {
        Documental doc = new Documental(partes[1], Integer.parseInt(partes[2]), partes[3], partes[4]);
        if (partes.length > 5) {
            doc.setInvestigador(new Investigador(partes[5], partes[6]));
        }
        return doc;
    }

    private DirectoDeTwitch crearTwitchDesdeDatos(String[] partes) {
        DirectoDeTwitch directo = new DirectoDeTwitch(partes[1], Integer.parseInt(partes[2]), partes[3], partes[4]);
        directo.actualizarEspectadores(Integer.parseInt(partes[5]));
        return directo;
    }

    private Podcast crearPodcastDesdeDatos(String[] partes) {
        return new Podcast(partes[1], Integer.parseInt(partes[2]), partes[3], partes[4], Integer.parseInt(partes[5]));
    }
}