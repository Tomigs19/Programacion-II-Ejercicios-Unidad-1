public class ReservaAirbnb {
    private String nombreHuesped;
    private int noches;
    private double precioPorNoche;

    public ReservaAirbnb(String nombreHuesped, int noches, double precioPorNoche) {
        this.nombreHuesped=nombreHuesped;
        this.noches=noches;
        this.precioPorNoche=precioPorNoche;

        if (noches>0) {
            this.noches=noches;
        } else {
            System.out.println("Error: Las noches deben ser mayor a cero");
        }

        if (precioPorNoche>0) {
            this.precioPorNoche=precioPorNoche;
        } else {
            System.out.println("Error: El precio debe ser mayor a cero");
        }
        }
    public double calcularTotal() {
        double total = precioPorNoche * noches;
        return total;
    }
    public void mostrarDetalles() {
            System.out.println("Nombre del huesped: " + nombreHuesped);
            System.out.println("Noches: " + noches);
            System.out.println("Precio por noche: " + precioPorNoche);
            System.out.println("Precio total: " + calcularTotal());
        }
    }

