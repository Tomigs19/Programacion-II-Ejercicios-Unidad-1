public class ArticuloLibreria {

    private String descripcion;
    private double precioUnitario;
    private int stock;

    public ArticuloLibreria(String descripcion, double precioUnitario, int stock) {

        this.descripcion = descripcion;

        if (precioUnitario >= 0) {
            this.precioUnitario = precioUnitario;
        } else {
            this.precioUnitario = 0;
            System.out.println("Error: el precio no puede ser negativo.");
        }

        if (stock >= 0) {
            this.stock = stock;
        } else {
            this.stock = 0;
            System.out.println("Error: el stock no puede ser negativo.");
        }
    }

    public void aplicarAumento(double porcentaje) {

        if (porcentaje > 0) {
            precioUnitario = precioUnitario * (1 + porcentaje / 100);
            System.out.println("Aumento aplicado correctamente.");
        } else {
            System.out.println("Error: el porcentaje debe ser positivo.");
        }
    }

    public void vender(int cantidad) {

        if (cantidad > 0) {

            if (cantidad <= stock) {
                stock = stock - cantidad;
                System.out.println("Venta realizada correctamente.");
            } else {
                System.out.println("Error: no hay suficiente stock disponible.");
            }

        } else {
            System.out.println("Error: la cantidad debe ser mayor a cero.");
        }
    }

    public void mostrarInformacion() {

        System.out.println("Articulo: " + descripcion);
        System.out.println("Precio unitario: $" + precioUnitario);
        System.out.println("Stock disponible: " + stock);
    }
}

