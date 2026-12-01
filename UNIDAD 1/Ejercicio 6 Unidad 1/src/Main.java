public class Main {

    public static void main(String[] args) {


        BoletoVuelo boleto1 = new BoletoVuelo("Juan", "Buenos Aires", 100000, true);

        BoletoVuelo boleto2 = new BoletoVuelo("Maria", "Cordoba", 100000, false);

        double precio1 = boleto1.calcularPrecioFinal();
        double precio2 = boleto2.calcularPrecioFinal();


        System.out.println("BOLETO 1");
        System.out.println("Pasajero: Juan");
        System.out.println("Destino: Buenos Aires");
        System.out.println("Con equipaje extra");
        System.out.println("Precio final: $" + precio1);

        System.out.println("----------------------");

        System.out.println("BOLETO 2");
        System.out.println("Pasajero: Maria");
        System.out.println("Destino: Cordoba");
        System.out.println("Sin equipaje extra");
        System.out.println("Precio final: $" + precio2);
    }
}
