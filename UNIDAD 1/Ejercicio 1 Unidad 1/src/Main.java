public class Main {
    static void main(String[] args) {
        ReservaAirbnb reserva = new ReservaAirbnb("Tomas",
                4, 30000);

        reserva.calcularTotal();
        reserva.mostrarDetalles();
    }
}
