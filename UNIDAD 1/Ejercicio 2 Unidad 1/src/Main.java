public class Main {
    static void main(String[] args) {
        Vino vinoTinto = new Vino("Tinto", "Cabernet",  20000,  5);

        vinoTinto.venderBotellas(4);
        vinoTinto.reponerStock(7);
        vinoTinto.mostrarInventario();
    }
}
