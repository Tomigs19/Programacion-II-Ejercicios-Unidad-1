public class Main {

     static void main(String[] args) {

        TanqueAgua tanque1 = new TanqueAgua(1000, 400);

        System.out.println("ESTADO INICIAL");
        tanque1.mostrarEstado();

        System.out.println("----------------------");

        System.out.println("Cargando 300 litros...");
        tanque1.llenar(300);

        System.out.println("----------------------");

        System.out.println("Consumiendo 200 litros...");
        tanque1.consumir(200);

        System.out.println("----------------------");

        System.out.println("Intentando cargar 700 litros...");
        tanque1.llenar(700);

        System.out.println("----------------------");

        System.out.println("ESTADO FINAL");
        tanque1.mostrarEstado();
    }
}

