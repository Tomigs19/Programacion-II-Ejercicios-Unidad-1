public class PiezaIndustrial {

    private String codigoPieza;
    private double longitudMilimetros;
    private double longitudEstandar;

    public PiezaIndustrial(String codigoPieza, double longitudMilimetros, double longitudEstandar) {

        this.codigoPieza = codigoPieza;

        if (longitudMilimetros > 0) {
            this.longitudMilimetros = longitudMilimetros;
        } else {
            System.out.println("Error: la longitud de la pieza debe ser positiva.");
            this.longitudMilimetros = 0;
        }

        if (longitudEstandar > 0) {
            this.longitudEstandar = longitudEstandar;
        } else {
            System.out.println("Error: la longitud estándar debe ser positiva.");
            this.longitudEstandar = 0;
        }
    }

    public boolean esAceptable() {

        double diferencia = Math.abs(longitudMilimetros - longitudEstandar);

        if (diferencia <= 0.5) {
            return true;
        } else {
            return false;
        }
    }

    public void mostrarDictamen() {

        System.out.println("Código de pieza: " + codigoPieza);
        System.out.println("Longitud medida: " + longitudMilimetros + " mm");
        System.out.println("Longitud estándar: " + longitudEstandar + " mm");

        if (esAceptable()) {
            System.out.println("Resultado: PIEZA ACEPTADA");
        } else {
            System.out.println("Resultado: PIEZA RECHAZADA");
        }
    }
}

