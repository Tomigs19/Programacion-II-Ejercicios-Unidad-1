public class Videojuego {

    private String nombre;
    private String genero;
    private double horasJugadas;

    public Videojuego(String nombre, String genero, double horasJugadas) {

        this.nombre = nombre;
        this.genero = genero;

        if (horasJugadas >= 0) {
            this.horasJugadas = horasJugadas;
        } else {
            this.horasJugadas = 0;
            System.out.println("Error: las horas no pueden ser negativas.");
        }
    }

    public void registrarSesion(double horas) {

        if (horas > 0) {
            horasJugadas += horas;
        } else {
            System.out.println("Error: la sesión debe ser mayor a cero.");
        }
    }

    public boolean esJuegoProlongado() {

        return horasJugadas > 50;
    }

    public void mostrarInformacion() {

        System.out.println("Videojuego: " + nombre);
        System.out.println("Género: " + genero);
        System.out.println("Horas jugadas: " + horasJugadas);
        System.out.println("¿Es prolongado?: " + esJuegoProlongado());
        System.out.println("-------------------------");
    }
}

