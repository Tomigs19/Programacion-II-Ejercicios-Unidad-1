public class Factura {

    private String numeroFactura;
    private String cliente;
    private double montoNeto;

    public Factura(String numeroFactura, String cliente, double montoNeto) {

        this.numeroFactura = numeroFactura;
        this.cliente = cliente;

        if (montoNeto >= 0) {
            this.montoNeto = montoNeto;
        } else {
            this.montoNeto = 0;
            System.out.println("Error: el monto neto no puede ser negativo.");
        }
    }

    public double calcularTotalConIVA() {

        return montoNeto * 1.21;
    }

    public void mostrarDetalle() {

        double iva = montoNeto * 0.21;
        double total = calcularTotalConIVA();

        System.out.println("Numero de factura: " + numeroFactura);
        System.out.println("Cliente: " + cliente);
        System.out.println("Monto neto: $" + montoNeto);
        System.out.println("IVA (21%): $" + iva);
        System.out.println("Total con IVA: $" + total);
    }
}
