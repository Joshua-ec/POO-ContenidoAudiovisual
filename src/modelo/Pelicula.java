package modelo;

import java.util.ArrayList;
import java.util.List;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private List<Actor> actores;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
        this.actores = new ArrayList<>();
    }

    public void agregarActor(Actor actor) {
        this.actores.add(actor);
    }

    public List<Actor> getActores() {
        return actores;
    }

    public String getEstudio() {
        return estudio;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la Pelicula:");
        System.out.println("ID: " + getId() + " | Titulo: " + getTitulo());
        System.out.println("Estudio: " + estudio);
        System.out.print("Actores: ");
        for (Actor a : actores) {
            System.out.print(a.getNombre() + " ");
        }
        System.out.println("\n");
    }
}