public class TomoManga {

    private String tituloObra;
    private int numeroVolumen;
    private double precioCompra;
    private boolean leido;


    public TomoManga(String tituloObra, int numeroVolumen, double precioCompra) {

        this.tituloObra = tituloObra;

        if (numeroVolumen >= 0) {
            this.numeroVolumen = numeroVolumen;
        } else {
            System.out.println("Error: el número de volumen no puede ser negativo.");
            this.numeroVolumen = 0;
        }

        if (precioCompra >= 0) {
            this.precioCompra = precioCompra;
        } else {
            System.out.println("Error: el precio no puede ser negativo.");
            this.precioCompra = 0;
        }

        this.leido = false;
    }

    public void marcarComoLeido() {
        leido = true;
    }

    public void estadoLectura() {

        if (leido == true) {
            System.out.println("Estado de lectura: Finalizado");
        } else {
            System.out.println("Estado de lectura: Pendiente");
        }
    }
}

