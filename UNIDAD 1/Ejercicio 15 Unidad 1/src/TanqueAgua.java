public class TanqueAgua {

    private double capacidadMaximaLitros;
    private double nivelActualLitros;

    public TanqueAgua(double capacidadMaximaLitros, double nivelActualLitros) {

        if (capacidadMaximaLitros > 0) {
            this.capacidadMaximaLitros = capacidadMaximaLitros;
        } else {
            System.out.println("Error: la capacidad máxima debe ser mayor que cero.");
            this.capacidadMaximaLitros = 1;
        }

        if (nivelActualLitros >= 0 && nivelActualLitros <= this.capacidadMaximaLitros) {
            this.nivelActualLitros = nivelActualLitros;
        } else {
            System.out.println("Error: el nivel inicial no es válido.");
            this.nivelActualLitros = 0;
        }
    }

    public void llenar(double litros) {

        if (litros > 0) {

            if (nivelActualLitros + litros <= capacidadMaximaLitros) {

                nivelActualLitros = nivelActualLitros + litros;
                System.out.println("Carga realizada correctamente.");

            } else {

                double espacioDisponible = capacidadMaximaLitros - nivelActualLitros;

                nivelActualLitros = capacidadMaximaLitros;

                System.out.println("El tanque alcanzó su capacidad máxima.");
                System.out.println("Se cargaron solamente " + espacioDisponible + " litros.");
            }

        } else {
            System.out.println("Error: la cantidad de litros debe ser mayor que cero.");
        }
    }

    public void consumir(double litros) {

        if (litros > 0 && litros <= nivelActualLitros) {

            nivelActualLitros = nivelActualLitros - litros;

            System.out.println("Consumo realizado correctamente.");

        } else {
            System.out.println("Error: cantidad inválida o agua insuficiente.");
        }
    }

    public double calcularPorcentajeLlenado() {

        return (nivelActualLitros * 100) / capacidadMaximaLitros;
    }

    public void mostrarEstado() {

        System.out.println("Capacidad máxima: " + capacidadMaximaLitros + " litros");
        System.out.println("Nivel actual: " + nivelActualLitros + " litros");
        System.out.println("Porcentaje de llenado: " + calcularPorcentajeLlenado() + "%");
    }
}

