import java.sql.SQLOutput;

public class Vino {
    String etiqueta;
    String varietal;
    double precio;
    int stockBotellas;

    public Vino(String etiqueta, String varietal, double precio, int stockBotellas) {
        this.etiqueta = etiqueta;
        this.varietal = varietal;
        this.precio = precio;

        if (stockBotellas >= 0) {
            this.stockBotellas = stockBotellas;
        } else {
            System.out.println("Error: El stock no puede ser negativo");
        }
    }
    public void venderBotellas(int cantidad) {
       if (stockBotellas>=cantidad) {
           stockBotellas=stockBotellas-cantidad;
           System.out.println("Venta exitosa");
       } else {
           System.out.println("Stock Insuficiente");
       }
       }
       public void reponerStock(int cantidad) {
        if (cantidad>0) {
            stockBotellas=stockBotellas + cantidad;
            System.out.println("Stock actualizado");
        } else {
            System.out.println("Error: La cantidad debe ser mayor a cero");
        }
       }
       public void mostrarInventario() {
           System.out.println("Etiqueta: " + etiqueta);
           System.out.println("Varietal: " + varietal);
           System.out.println("Precio: $" + precio);
           System.out.println("Stock de Botellas: " + stockBotellas);
       }
}
