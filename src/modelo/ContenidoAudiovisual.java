package modelo;
/* * Esta es la clase madre del sistema y no se puede instanciar directamente (es abstracta),
 * pero sirve para que todas las demas clases (Peliculas, Series, etc) compartan
 * los mismos datos basicos como el ID, titulo y genero
 */
public abstract class ContenidoAudiovisual {
    private static int contar = 0;
    private int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    public ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
    	// Genera un ID automatico y unico para cada contenido que vayamos creando
    	this.id = contar++;
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public void setDuracionEnMinutos(int duracionEnMinutos) {
        this.duracionEnMinutos = duracionEnMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
 // Cada clase hija decidira como mostrar su propia informacion en pantalla
    public abstract void mostrarDetalles();
}