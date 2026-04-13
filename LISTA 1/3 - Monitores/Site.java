public class Site {
    private int leitoresAtivos; 
    private boolean escritorAtivo; 

    public synchronized void iniciarLeitura(String nome) {
        while(escritorAtivo) {
            try {
                System.out.println(nome + " está esperando para ler. (leitores ativos: " + leitoresAtivos + ")");
                wait();

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        leitoresAtivos++; 
        System.out.println(nome + " começou a ler. (leitores ativos: " + leitoresAtivos + ")");

    }

    public synchronized void terminarLeitura(String nome) {
        leitoresAtivos--; 
        System.out.println(nome + " terminou de ler. (leitores ativos: " + leitoresAtivos + ")");
        notifyAll(); 
    }

    public synchronized void iniciarEscrita(String nome) {
        while(leitoresAtivos != 0 || escritorAtivo) {
            try {
                System.out.println(nome + " está aguardando para escrever.");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println(nome + " começou a escrever.");
        escritorAtivo = true; 
    }

    public synchronized void terminarEscrita(String nome) {
        escritorAtivo = false; 
        System.out.println(nome + " terminou de escrever.");
        notifyAll(); 
    }
}