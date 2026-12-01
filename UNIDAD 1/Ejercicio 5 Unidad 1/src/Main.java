public class Main {

     static void main(String[] args) {


        MedidorElectrico medidor1 = new MedidorElectrico("MED-001", 1500, 1800);

        System.out.println("DATOS INICIALES");
        medidor1.mostrarDetalle();

        System.out.println("----------------------");

        
        medidor1.registrarNuevaLectura(2100);

        System.out.println("----------------------");

        System.out.println("DATOS ACTUALIZADOS");
        medidor1.mostrarDetalle();
    }
}
