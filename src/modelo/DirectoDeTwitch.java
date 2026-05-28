package modelo;

public class DirectoDeTwitch extends ContenidoAudiovisual {
    private String plataforma;
    private int espectadoresActuales;

    public DirectoDeTwitch(String titulo, int duracionEnMinutos, String genero, String plataforma) {
        super(titulo, duracionEnMinutos, genero);
        this.plataforma = plataforma;
        this.espectadoresActuales = 0;
    }

    public void actualizarEspectadores(int nuevosEspectadores) {
        this.espectadoresActuales = nuevosEspectadores;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public int getEspectadoresActuales() {
        return espectadoresActuales;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Streaming en Vivo:");
        System.out.println("ID: " + getId());
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Espectadores en vivo: " + espectadoresActuales);
        System.out.println();
    }
}