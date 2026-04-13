import java.util.Random; 

public class Jogador implements Runnable {
    private String nome; 
    private Jogo jogo; 
    private boolean ehA; 

    public Jogador(String nome, Jogo jogo, boolean ehA) {
        this.nome = nome; 
        this.jogo = jogo; 
        this.ehA = ehA; 
    }

    @Override
    public void run() {
        Random random = new Random(); 

        for (int i = 0; i < 50; i++) {
            boolean sucesso = random.nextBoolean(); 

            jogo.mutex.lock(); 

            try {
                if (sucesso) {
                    if (ehA) {
                        jogo.tampinhaA--; 
                        jogo.tampinhaB++; 
                        System.out.println(nome + " acertou! " + "A:" + jogo.tampinhaA + " | B:" + jogo.tampinhaB);
                    } else {
                        jogo.tampinhaA++; 
                        jogo.tampinhaB--; 
                        System.out.println(nome + " acertou! " + "A:" + jogo.tampinhaA + " | B:" + jogo.tampinhaB);
                    }
    
                } else {
                    System.out.println(nome + " errou! " + "A:" + jogo.tampinhaA + " | B:" + jogo.tampinhaB);
                }

                if (jogo.tampinhaA == 0 || jogo.tampinhaB == 0) {
                    jogo.acabou = true; 
                }
            
            } finally {
                jogo.mutex.unlock(); 
            }

            if (jogo.acabou) break; 
        }
    }
}

