public class Temporizador {

    private int minutos;
    private int segundos;

    public Temporizador(int minutos, int segundos) {

        if (minutos >= 0) {
            this.minutos = minutos;
        } else {
            System.out.println("Error: los minutos no pueden ser negativos.");
            this.minutos = 0;
        }

        if (segundos >= 0 && segundos <= 59) {
            this.segundos = segundos;
        } else {
            System.out.println("Error: los segundos deben estar entre 0 y 59.");
            this.segundos = 0;
        }
    }

    public void avanzarSegundos(int cantidad) {

        if (cantidad > 0) {

            int tiempoTotal = minutos * 60 + segundos;

            tiempoTotal = tiempoTotal + cantidad;

            minutos = tiempoTotal / 60;
            segundos = tiempoTotal % 60;

            System.out.println("El tiempo se actualizó correctamente.");

        } else {
            System.out.println("Error: la cantidad de segundos debe ser mayor que cero.");
        }
    }

    public void mostrarTiempo() {

        System.out.println("Tiempo actual: " + minutos + " minutos y " + segundos + " segundos.");
    }
}

