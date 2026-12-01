public class Main {

    public static void main(String[] args) {

        Temporizador temporizador1 = new Temporizador(2, 30);

        System.out.println("TIEMPO INICIAL");
        temporizador1.mostrarTiempo();

        System.out.println("----------------------");

        temporizador1.avanzarSegundos(100);

        System.out.println("----------------------");

        System.out.println("TIEMPO FINAL");
        temporizador1.mostrarTiempo();
    }
}
