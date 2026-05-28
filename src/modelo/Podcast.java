package modelo;

public class Podcast extends ContenidoAudiovisual {
    private String anfitrion;
    private int numeroEpisodio;

    public Podcast(String titulo, int duracionEnMinutos, String genero, String anfitrion, int numeroEpisodio) {
        super(titulo, duracionEnMinutos, genero);
        this.anfitrion = anfitrion;
        this.numeroEpisodio = numeroEpisodio;
    }

    public String getAnfitrion() {
        return anfitrion;
    }

    public int getNumeroEpisodio() {
        return numeroEpisodio;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Podcast:");
        System.out.println("ID: " + getId());
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Host: " + anfitrion);
        System.out.println("Episodio Nro: " + numeroEpisodio);
        System.out.println("Duracion: " + getDuracionEnMinutos() + " min");
        System.out.println();
    }
}