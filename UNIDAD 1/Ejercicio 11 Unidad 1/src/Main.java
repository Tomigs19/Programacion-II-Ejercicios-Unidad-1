public class Main {

    public static void main(String[] args) {

        CuentaAhorros cuenta1 = new CuentaAhorros("CA-001", 100000, 12);

        System.out.println("SALDO INICIAL");
        cuenta1.mostrarCuenta();

        System.out.println("----------------------");

        cuenta1.depositar(50000);

        System.out.println("Saldo después del depósito: $" + cuenta1.getSaldo());

        System.out.println("----------------------");

        cuenta1.aplicarInteresMensual();

        System.out.println("----------------------");

        System.out.println("SALDO FINAL");
        cuenta1.mostrarCuenta();
    }
}

