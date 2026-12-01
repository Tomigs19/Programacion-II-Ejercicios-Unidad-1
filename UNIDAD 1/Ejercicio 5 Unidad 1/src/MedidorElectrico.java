public class MedidorElectrico {

    private String numeroMedidor;
    private double lecturaAnterior;
    private double lecturaActual;


    public MedidorElectrico(String numeroMedidor, double lecturaAnterior, double lecturaActual) {

        this.numeroMedidor = numeroMedidor;

        this.lecturaAnterior = lecturaAnterior;

        if (lecturaActual >= lecturaAnterior) {
            this.lecturaActual = lecturaActual;
        } else {
            System.out.println("Error: la lectura actual no puede ser menor que la anterior.");
            this.lecturaActual = lecturaAnterior;
        }
    }


    public String getNumeroMedidor() {
        return numeroMedidor;
    }

    public double getLecturaAnterior() {
        return lecturaAnterior;
    }

    public double getLecturaActual() {
        return lecturaActual;
    }


    public double calcularConsumo() {
        return lecturaActual - lecturaAnterior;
    }


    public void registrarNuevaLectura(double nuevaLectura) {

        if (nuevaLectura >= lecturaActual) {
            lecturaAnterior = lecturaActual;
            lecturaActual = nuevaLectura;

            System.out.println("Nueva lectura registrada correctamente.");

        } else {
            System.out.println("Error: la nueva lectura no puede ser menor que la actual.");
        }
    }


    public void mostrarDetalle() {

        System.out.println("Número de medidor: " + numeroMedidor);
        System.out.println("Lectura anterior: " + lecturaAnterior);
        System.out.println("Lectura actual: " + lecturaActual);
        System.out.println("Consumo eléctrico: " + calcularConsumo() + " kWh");
    }
}

