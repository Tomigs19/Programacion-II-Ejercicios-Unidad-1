public class CuentaAhorros {

    private String numeroCuenta;
    private double saldo;
    private double tasaInteresAnual;

    public CuentaAhorros(String numeroCuenta, double saldo, double tasaInteresAnual) {

        this.numeroCuenta = numeroCuenta;

        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Error: el saldo no puede ser negativo.");
            this.saldo = 0;
        }

        if (tasaInteresAnual >= 0) {
            this.tasaInteresAnual = tasaInteresAnual;
        } else {
            System.out.println("Error: la tasa de interés no puede ser negativa.");
            this.tasaInteresAnual = 0;
        }
    }

    public void depositar(double cantidad) {

        if (cantidad > 0) {
            saldo = saldo + cantidad;
            System.out.println("Depósito realizado correctamente.");
        } else {
            System.out.println("Error: el depósito debe ser mayor que cero.");
        }
    }

    public void retirar(double cantidad) {

        if (cantidad > 0 && cantidad <= saldo) {
            saldo = saldo - cantidad;
            System.out.println("Retiro realizado correctamente.");
        } else {
            System.out.println("Error: cantidad inválida o saldo insuficiente.");
        }
    }

    public void aplicarInteresMensual() {

        double interes = saldo * (tasaInteresAnual / 12) / 100;

        saldo = saldo + interes;

        System.out.println("Interés mensual aplicado: $" + interes);
    }

    public void mostrarCuenta() {

        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo actual: $" + saldo);
        System.out.println("Tasa de interés anual: " + tasaInteresAnual + "%");
    }

    public double getSaldo() {
        return saldo;
    }
}

