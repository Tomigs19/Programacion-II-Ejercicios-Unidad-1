public class Main {

     static void main(String[] args) {

        MembresiaGimnasio socio1 = new MembresiaGimnasio("40123456", "Juan Perez");

        System.out.println("ESTADO INICIAL");
        socio1.mostrarInformacion();

        System.out.println("--------------------");

        socio1.pagarCuota();

        System.out.println("ESTADO ACTUALIZADO");
        socio1.mostrarInformacion();
    }
}

