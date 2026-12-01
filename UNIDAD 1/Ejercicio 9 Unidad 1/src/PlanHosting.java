public class PlanHosting {

    private String nombreDominio;
    private int capacidadMaximaGB;
    private double espacioOcupadoGB;

    public PlanHosting(String nombreDominio, int capacidadMaximaGB, double espacioOcupadoGB) {

        this.nombreDominio = nombreDominio;

        if (capacidadMaximaGB > 0) {
            this.capacidadMaximaGB = capacidadMaximaGB;
        } else {
            System.out.println("Error: la capacidad máxima debe ser mayor que cero.");
            this.capacidadMaximaGB = 1;
        }

        if (espacioOcupadoGB >= 0 && espacioOcupadoGB <= this.capacidadMaximaGB) {
            this.espacioOcupadoGB = espacioOcupadoGB;
        } else {
            System.out.println("Error: el espacio ocupado no es válido.");
            this.espacioOcupadoGB = 0;
        }
    }

    public void subirArchivos(double pesoGB) {

        if (pesoGB <= 0) {
            System.out.println("Error: el peso del archivo debe ser mayor que cero.");

        } else if (espacioOcupadoGB + pesoGB <= capacidadMaximaGB) {

            espacioOcupadoGB = espacioOcupadoGB + pesoGB;

            System.out.println("Archivo subido correctamente.");
            System.out.println("Espacio ocupado: " + espacioOcupadoGB + " GB");

        } else {
            System.out.println("ALERTA: no hay espacio suficiente para subir el archivo.");
            System.out.println("Espacio disponible: " +
                    (capacidadMaximaGB - espacioOcupadoGB) + " GB");
        }
    }

    public void mostrarEstado() {

        System.out.println("Dominio: " + nombreDominio);
        System.out.println("Capacidad máxima: " + capacidadMaximaGB + " GB");
        System.out.println("Espacio ocupado: " + espacioOcupadoGB + " GB");
        System.out.println("Espacio disponible: " +
                (capacidadMaximaGB - espacioOcupadoGB) + " GB");
    }
}

