public class Main {

     static void main(String[] args) {

        Videojuego juego1 = new Videojuego("God of War", "Acción", 20);
        Videojuego juego2 = new Videojuego("Minecraft", "Supervivencia", 35);

        juego1.registrarSesion(15);
        juego1.registrarSesion(10);

        juego2.registrarSesion(20);
        juego2.registrarSesion(5);

        juego1.mostrarInformacion();
        juego2.mostrarInformacion();
    }
}

