public class Main {
    static void main(String[] args) {
        EstudianteUniversitario estudiante1 = new EstudianteUniversitario("123", "Tomas Garcia", 4);
        EstudianteUniversitario estudiante2 = new EstudianteUniversitario("456", "Franco Salinas", 4);

        if (estudiante1.estaAprobado()) {
            System.out.println(estudiante1.getNombreCompleto() + " aprobó la materia");
        } else {
            System.out.println(estudiante1.getNombreCompleto() + " no aprobó la materia");
        }

        if (estudiante2.estaAprobado()) {
            System.out.println(estudiante2.getNombreCompleto() + " aprobó la materia");
        } else {
            System.out.println(estudiante2.getNombreCompleto() + " no aprobó la materia");
        }
    }
    }



