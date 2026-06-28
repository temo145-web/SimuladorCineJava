// Esta clase guarda los datos de una pelicula
public class Pelicula {
    private String titulo;
    private String genero;
    private int duracionMinutos;
    private String clasificacion;
    private double precioBase;

    // Constructor para crear una pelicula con sus datos principales
    public Pelicula(String titulo, String genero, int duracionMinutos, String clasificacion, double precioBase) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracionMinutos = duracionMinutos;
        this.clasificacion = clasificacion;
        this.precioBase = precioBase;
    }

    // Muestra la informacion de la pelicula en consola
    public void mostrarInformacion() {
        System.out.println("Pelicula: " + titulo);
        System.out.println("Genero: " + genero);
        System.out.println("Duracion: " + duracionMinutos + " minutos");
        System.out.println("Clasificacion: " + clasificacion);
        System.out.println("Precio base: $" + precioBase);
    }

    public String getTitulo() {
        return titulo;
    }

    public double getPrecioBase() {
        return precioBase;
    }
}
