public class ProyectoSoftware {

    private String nombreProyecto;
    private String clienteEmpresa;
    private int faseActual;

    public ProyectoSoftware(String nombreProyecto, String clienteEmpresa) {

        this.nombreProyecto = nombreProyecto;
        this.clienteEmpresa = clienteEmpresa;
        this.faseActual = 1;
    }

    public void avanzarFase() {

        if (faseActual < 3) {
            faseActual++;
            System.out.println("El proyecto avanzó a la siguiente fase.");
        } else {
            System.out.println("El proyecto ya se encuentra en su fase final.");
        }
    }

    public String obtenerEstado() {

        if (faseActual == 1) {
            return "Análisis";
        } else if (faseActual == 2) {
            return "Desarrollo";
        } else {
            return "Despliegue";
        }
    }

    public void mostrarProyecto() {

        System.out.println("Proyecto: " + nombreProyecto);
        System.out.println("Cliente: " + clienteEmpresa);
        System.out.println("Fase actual: " + obtenerEstado());
    }
}

