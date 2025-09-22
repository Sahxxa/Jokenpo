public class GameLauncher {

    public static void main(String[] args) {
        final int VITORIAS_PARA_VENCER = 3;

        JokenpoGame jogo = new JokenpoGame("Alice", "Bruno", "Carla", VITORIAS_PARA_VENCER);

        jogo.jogar();
    }
}