public class Main {
    static void main(String[] args) {

                Perro perro1 = new Perro("Max", "Ovejero Alemán", 9, 35.5);

                Perro perro2 = new Perro("Toby", "Mestizo", 4, 12.0);

                System.out.println("Nombre: " + perro1.getNombre());
                System.out.println("Raza: " + perro1.getRaza());
                System.out.println("Edad: " + perro1.getEdadAnios());
                System.out.println("Peso: " + perro1.getPesoKg() + " kg");
                System.out.println(perro1.requiereRevisionAnual());

                System.out.println("-----------------------");

                System.out.println("Nombre: " + perro2.getNombre());
                System.out.println("Raza: " + perro2.getRaza());
                System.out.println("Edad: " + perro2.getEdadAnios());
                System.out.println("Peso: " + perro2.getPesoKg() + " kg");
                System.out.println(perro2.requiereRevisionAnual());

            }
        }
