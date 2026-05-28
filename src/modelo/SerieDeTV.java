package modelo;

import java.util.ArrayList;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {
    private List<Temporada> listaTemporadas;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero) {
        super(titulo, duracionEnMinutos, genero);
        this.listaTemporadas = new ArrayList<>();
    }

    public void añadirTemporada(int numero, int episodios) {
        Temporada nuevaTemporada = new Temporada(numero, episodios);
        this.listaTemporadas.add(nuevaTemporada);
    }

    public List<Temporada> getListaTemporadas() {
        return listaTemporadas;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la Serie:");
        System.out.println("ID: " + getId() + " | Titulo: " + getTitulo());
        System.out.println("Total Temporadas: " + listaTemporadas.size());
        for (Temporada t : listaTemporadas) {
            System.out.println("- Temporada " + t.getNumero() + " (" + t.getEpisodios() + " episodios)");
        }
        System.out.println();
    }
}