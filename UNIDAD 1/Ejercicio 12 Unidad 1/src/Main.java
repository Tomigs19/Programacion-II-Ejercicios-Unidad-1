public class Main {

    public static void main(String[] args) {

        PiezaIndustrial pieza1 = new PiezaIndustrial("P001", 100.3, 100);

        PiezaIndustrial pieza2 = new PiezaIndustrial("P002", 101, 100);

        System.out.println("CONTROL DE CALIDAD - PIEZA 1");
        pieza1.mostrarDictamen();

        System.out.println("----------------------");

        System.out.println("CONTROL DE CALIDAD - PIEZA 2");
        pieza2.mostrarDictamen();
    }
}

