public class EstudianteUniversitario {
    private String legajo;
    private String nombreCompleto;
    private double calificacionFinal;

    public EstudianteUniversitario(String legajo, String nombreCompleto, double calificacionFinal) {
        this.legajo=legajo;
        this.nombreCompleto=nombreCompleto;

        if (calificacionFinal>=0 && calificacionFinal<=10) {
            this.calificacionFinal=calificacionFinal;
        } else {
            System.out.println("Error: La calificacion debe estar entre 0 y 10");
        }
    }
    public String getLegajo() {
        return legajo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public double getCalificacionFinal() {
        return calificacionFinal;
    }

    public void setLegajo(String legajo) {
        this.legajo = legajo;
    }
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    public void setCalificacionFinal(double calificacionFinal) {

        if (calificacionFinal >= 0 && calificacionFinal <= 10) {
            this.calificacionFinal = calificacionFinal;
        } else {
            System.out.println("Error: La calificación debe estar entre 0 y 10");
        }
    }
    public boolean estaAprobado() {
        if (calificacionFinal>=6.0) {
            return true;
        } else {
            return false;
        }
    }
}
