public class Main {

    public static void main(String[] args) {

        TomoManga tomo1 = new TomoManga("One Piece", 3, 8500);

        System.out.println("ESTADO INICIAL");
        tomo1.estadoLectura();

        System.out.println("----------------------");

        tomo1.marcarComoLeido();

        System.out.println("ESTADO ACTUALIZADO");
        tomo1.estadoLectura();
    }
}

