// Programa principal para probar el simulador de cine
public class Main {
    public static void main(String[] args) {
        Pelicula pelicula1 = new Pelicula("Aventura Espacial", "Ciencia ficcion", 125, "B", 85.00);
        SalaCine sala1 = new SalaCine("Sala 3", 40);

        System.out.println("=== SIMULADOR DE CINE ===");
        pelicula1.mostrarInformacion();
        System.out.println();
        sala1.mostrarSala();

        System.out.println();
        Boleto compra1 = new Boleto(pelicula1, 3, true);

        // Primero se intenta vender los boletos en la sala
        if (sala1.venderBoletos(compra1.getCantidad())) {
            compra1.mostrarResumen();
        }

        System.out.println();
        System.out.println("Estado final de la sala:");
        sala1.mostrarSala();
    }
}
