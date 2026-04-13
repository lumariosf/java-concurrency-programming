public class Leitor implements Runnable {
    private String nome; 
    private Site artigo; 

    public Leitor (String nome, Site artigo) {
        this.nome = nome; 
        this.artigo = artigo;
    }

    @Override
    public void run() {
        try {
            Thread.sleep((long)(Math.random() * 2000));
            artigo.iniciarLeitura(nome);

            Thread.sleep(2000);

            artigo.terminarLeitura(nome);
        } catch (InterruptedException e) {
            e.printStackTrace(); 
        }
    }
}