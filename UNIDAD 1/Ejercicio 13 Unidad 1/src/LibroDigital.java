public class LibroDigital {

    private String isbn;
    private String titulo;
    private double tamanioMB;
    private int descargasTotales;

    public LibroDigital(String isbn, String titulo, double tamanioMB, int descargasTotales) {

        this.isbn = isbn;
        this.titulo = titulo;

        if (tamanioMB >= 0) {
            this.tamanioMB = tamanioMB;
        } else {
            System.out.println("Error: el tamaño no puede ser negativo.");
            this.tamanioMB = 0;
        }

        if (descargasTotales >= 0) {
            this.descargasTotales = descargasTotales;
        } else {
            System.out.println("Error: las descargas no pueden ser negativas.");
            this.descargasTotales = 0;
        }
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getTamanioMB() {
        return tamanioMB;
    }

    public int getDescargasTotales() {
        return descargasTotales;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setTamanioMB(double tamanioMB) {

        if (tamanioMB >= 0) {
            this.tamanioMB = tamanioMB;
        } else {
            System.out.println("Error: el tamaño no puede ser negativo.");
        }
    }

    public void setDescargasTotales(int descargasTotales) {

        if (descargasTotales >= 0) {
            this.descargasTotales = descargasTotales;
        } else {
            System.out.println("Error: las descargas no pueden ser negativas.");
        }
    }

    public void registrarDescarga() {
        descargasTotales++;
    }

    public double calcularEspacioConsumido() {
        return tamanioMB * descargasTotales;
    }
}

