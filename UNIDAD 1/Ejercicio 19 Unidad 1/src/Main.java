public class Main {

    public static void main(String[] args) {

        ArticuloLibreria articulo1 = new ArticuloLibreria("Cuaderno", 2500, 100);

        System.out.println("ESTADO INICIAL");
        articulo1.mostrarInformacion();

        System.out.println("-------------------------");

        articulo1.aplicarAumento(15);

        articulo1.vender(20);

        System.out.println("-------------------------");

        System.out.println("BALANCE FINAL");
        articulo1.mostrarInformacion();
    }
}

