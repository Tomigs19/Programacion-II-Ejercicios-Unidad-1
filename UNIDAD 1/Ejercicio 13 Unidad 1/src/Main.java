public class Main {

    public static void main(String[] args) {

        LibroDigital libro1 = new LibroDigital("978-987-123", "Java desde cero", 25, 0);

        System.out.println("LIBRO DIGITAL");
        System.out.println("Título: " + libro1.getTitulo());
        System.out.println("ISBN: " + libro1.getIsbn());
        System.out.println("Tamaño: " + libro1.getTamanioMB() + " MB");

        System.out.println("----------------------");

        libro1.registrarDescarga();
        libro1.registrarDescarga();
        libro1.registrarDescarga();
        libro1.registrarDescarga();
        libro1.registrarDescarga();

        System.out.println("Descargas totales: " + libro1.getDescargasTotales());

        System.out.println("Espacio consumido: " +
                libro1.calcularEspacioConsumido() + " MB");
    }
}

