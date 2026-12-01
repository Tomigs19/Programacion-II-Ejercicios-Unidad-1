public class Main {

     static void main(String[] args) {

        PartidoFutbol partido1 = new PartidoFutbol("Argentina", "Francia");

        partido1.golLocal();
        partido1.golLocal();
        partido1.golVisitante();
        partido1.golLocal();
        partido1.golVisitante();

        partido1.mostrarResultado();
    }
}

