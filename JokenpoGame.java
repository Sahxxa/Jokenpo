
public class JokenpoGame {

    private Player[] jogadores;
    private int numParaVencer;
    private int numRodadas;

    public JokenpoGame(String nome1, String nome2, String nome3, int numParaVencer){

        this.jogadores = new Player[3];
        this.jogadores[0] = new Player(nome1);
        this.jogadores[1] = new Player(nome2);
        this.jogadores[2] = new Player(nome3);

        this.numParaVencer = numParaVencer;
        this.numRodadas = 0;
    }

    private void exibirJogadas() {
        for (Player jogador : jogadores) {
            System.out.println(jogador.getNome() + ": " + traduzirJogada(jogador.getJogada()));
        }
    }

    private void verificarVencedorDaRodada() {
        int jogadaP1 = jogadores[0].getJogada();
        int jogadaP2 = jogadores[1].getJogada();
        int jogadaP3 = jogadores[2].getJogada();

        boolean todosIguais = (jogadaP1 == jogadaP2) && (jogadaP2 == jogadaP3);
        boolean todosDiferentes = (jogadaP1 != jogadaP2) && (jogadaP1 != jogadaP3) && (jogadaP2 != jogadaP3);

        if (todosIguais || todosDiferentes) {
            System.out.println("Empate! Ninguém pontua.");
            return;
        }

        int[] contagemJogadas = new int[3];
        contagemJogadas[jogadaP1]++;
        contagemJogadas[jogadaP2]++;
        contagemJogadas[jogadaP3]++;

        int jogadaVencedora = -1;

        if (contagemJogadas[0] > 0 && contagemJogadas[2] > 0) { jogadaVencedora = 0; } // Pedra vence Tesoura
        else if (contagemJogadas[2] > 0 && contagemJogadas[1] > 0) { jogadaVencedora = 2; } // Tesoura vence Papel
        else if (contagemJogadas[1] > 0 && contagemJogadas[0] > 0) { jogadaVencedora = 1; } // Papel vence Pedra

        String vencedoresDaRodada = "";
        for (Player jogador : jogadores) {
            if (jogador.getJogada() == jogadaVencedora) {
                jogador.somarVitorias();
                if (!vencedoresDaRodada.isEmpty()) {
                    vencedoresDaRodada += ", ";
                }
                vencedoresDaRodada += jogador.getNome();
            }
        }
        System.out.println("Vencedor(es): " + vencedoresDaRodada);
    }


    private void exibirPlacar() {
        String placar = "Placar: ";
        for (int i = 0; i < jogadores.length; i++) {
            placar += jogadores[i].getNome() + "=" + jogadores[i].getVitoria();
            if (i < jogadores.length - 1) {
                placar += " | ";
            }
        }
        System.out.println(placar + "\n");
    }

    private void anunciarVencedorFinal() {
        System.out.println("=== Fim de jogo ===");
        System.out.println("Rodadas totais: " + this.numRodadas);


        String placarFinal = "Placar final: ";
        for (int i = 0; i < jogadores.length; i++) {
            placarFinal += jogadores[i].getNome() + "=" + jogadores[i].getVitoria();
            if (i < jogadores.length - 1) {
                placarFinal += " | ";
            }
        }
        System.out.println(placarFinal);

        String vencedores = "";
        for (Player jogador : jogadores) {
            if (jogador.getVitoria() >= this.numParaVencer) {
                if (!vencedores.isEmpty()) {
                    vencedores += ", ";
                }
                vencedores += jogador.getNome();
            }
        }
        System.out.println("Vencedor: " + vencedores);
    }

    private boolean alguemVenceu() {
        for (Player jogador : jogadores) {
            if (jogador.getVitoria() >= this.numParaVencer) {
                return true;
            }
        }
        return false;
    }

    private String traduzirJogada(int jogada) {
        switch (jogada) {
            case 0: return "Pedra";
            case 1: return "Papel";
            case 2: return "Tesoura";
            default: return "Inválida";
        }
    }

    public void jogar(){
        System.out.println("=== Jokenpô ===");
        System.out.println("Alvo: " + numParaVencer +" vitórias");

        while (!alguemVenceu()) {
            this.numRodadas++;
            // ALTERADO: Formato do cabeçalho da rodada
            System.out.println("Rodada " + this.numRodadas + ":");

            for (Player jogador : jogadores) {
                jogador.fazerJogada();
            }

            exibirJogadas();
            verificarVencedorDaRodada();
            exibirPlacar();
        }

        anunciarVencedorFinal();
    }
}
