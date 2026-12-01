public class Main {

    public static void main(String[] args) {

        ProyectoSoftware proyecto1 = new ProyectoSoftware(
                "Sistema de Gestión",
                "Empresa ABC"
        );

        System.out.println("ESTADO INICIAL");
        proyecto1.mostrarProyecto();

        System.out.println("----------------------");

        proyecto1.avanzarFase();
        System.out.println("Fase actual: " + proyecto1.obtenerEstado());

        System.out.println("----------------------");

        proyecto1.avanzarFase();
        System.out.println("Fase actual: " + proyecto1.obtenerEstado());

        System.out.println("----------------------");

        proyecto1.avanzarFase();
        System.out.println("Fase actual: " + proyecto1.obtenerEstado());
    }
}
