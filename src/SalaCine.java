// Esta clase simula una sala de cine con asientos disponibles
public class SalaCine {
    private String nombreSala;
    private int asientosDisponibles;

    // Constructor de la sala
    public SalaCine(String nombreSala, int asientosDisponibles) {
        this.nombreSala = nombreSala;
        this.asientosDisponibles = asientosDisponibles;
    }

    // Revisa si hay lugar para vender boletos
    public boolean venderBoletos(int cantidad) {
        if (cantidad <= asientosDisponibles) {
            asientosDisponibles = asientosDisponibles - cantidad;
            System.out.println("Boletos vendidos correctamente.");
            return true;
        } else {
            System.out.println("No hay suficientes asientos disponibles.");
            return false;
        }
    }

    // Muestra datos sencillos de la sala
    public void mostrarSala() {
        System.out.println("Sala: " + nombreSala);
        System.out.println("Asientos disponibles: " + asientosDisponibles);
    }
}
