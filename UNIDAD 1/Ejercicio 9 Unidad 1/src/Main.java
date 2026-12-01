public class Main {

    public static void main(String[] args) {

        PlanHosting hosting1 = new PlanHosting("miweb.com", 10, 3);

        System.out.println("ESTADO INICIAL");
        hosting1.mostrarEstado();

        System.out.println("----------------------");

        System.out.println("Subiendo archivo de 2 GB:");
        hosting1.subirArchivos(2);

        System.out.println("----------------------");

        System.out.println("Subiendo archivo de 3 GB:");
        hosting1.subirArchivos(3);

        System.out.println("----------------------");

        System.out.println("Subiendo archivo de 4 GB:");
        hosting1.subirArchivos(4);

        System.out.println("----------------------");

        System.out.println("ESTADO FINAL");
        hosting1.mostrarEstado();
    }
}

