// Esta clase representa la compra de boletos para una pelicula
public class Boleto {
    private Pelicula pelicula;
    private int cantidad;
    private boolean descuentoEstudiante;

    // Constructor del boleto
    public Boleto(Pelicula pelicula, int cantidad, boolean descuentoEstudiante) {
        this.pelicula = pelicula;
        this.cantidad = cantidad;
        this.descuentoEstudiante = descuentoEstudiante;
    }

    // Calcula el precio sin descuento
    public double calcularSubtotal() {
        return pelicula.getPrecioBase() * cantidad;
    }

    // Si es estudiante, se descuenta el 15 por ciento
    public double calcularDescuento() {
        if (descuentoEstudiante) {
            return calcularSubtotal() * 0.15;
        }
        return 0;
    }

    // Calcula el total final del boleto
    public double calcularTotal() {
        return calcularSubtotal() - calcularDescuento();
    }

    // Muestra el resumen de la compra
    public void mostrarResumen() {
        System.out.println("=== RESUMEN DE BOLETOS ===");
        System.out.println("Pelicula: " + pelicula.getTitulo());
        System.out.println("Cantidad de boletos: " + cantidad);
        System.out.println("Subtotal: $" + calcularSubtotal());
        System.out.println("Descuento: $" + calcularDescuento());
        System.out.println("Total a pagar: $" + calcularTotal());
    }

    public int getCantidad() {
        return cantidad;
    }
}
