public class Main {
    public static void main(String[] args) throws InterruptedException {
        Jogo jogo = new Jogo(); 
        
        Jogador jogadorA = new Jogador("A", jogo, true); 
        Jogador jogadorB = new Jogador("B", jogo, false); 

        Thread tA = new Thread(jogadorA); 
        Thread tB = new Thread(jogadorB); 

        tA.start();
        tB.start();

        tA.join(); 
        tB.join(); 

        System.out.println("=== RESULTADO FINAL ===");
        System.out.println("Jogador A: " + jogo.tampinhaA + " tampinhas");
        System.out.println("Jogador B: " + jogo.tampinhaB + " tampinhas");
        if (jogo.tampinhaA > jogo.tampinhaB) {
            System.out.println("Vencedor: Jogador " + jogo.nomeB);
        } else if (jogo.tampinhaA < jogo.tampinhaB) {
            System.out.println("Vencedor: Jogador " + jogo.nomeA);
        } else {
            System.out.println("Empate!");
        }
    }
}