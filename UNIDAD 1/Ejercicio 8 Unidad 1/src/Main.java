public class Main {

     static void main(String[] args) {

        TermometroIoT termometro1 = new TermometroIoT(25);

        double fahrenheit = termometro1.obtenerFahrenheit();

        System.out.println("Temperatura en Celsius: " +
                termometro1.getTemperaturaCelsius() + " °C");

        System.out.println("Temperatura en Fahrenheit: " +
                fahrenheit + " °F");
    }
}

