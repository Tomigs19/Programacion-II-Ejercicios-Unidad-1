public class BoletoVuelo {

    private String pasajero;
    private String destino;
    private double tarifaBase;
    private boolean llevaEquipajeExtra;


    public BoletoVuelo(String pasajero, String destino, double tarifaBase, boolean llevaEquipajeExtra) {

        this.pasajero = pasajero;
        this.destino = destino;
        this.tarifaBase = tarifaBase;
        this.llevaEquipajeExtra = llevaEquipajeExtra;
    }

    public double calcularPrecioFinal() {

        if (llevaEquipajeExtra == true) {
            return tarifaBase * 1.20;
        } else {
            return tarifaBase;
        }
    }
}

