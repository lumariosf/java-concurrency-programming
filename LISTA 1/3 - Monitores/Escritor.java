public class Escritor implements Runnable {
    private String nome; 
    private Site artigo; 

    public Escritor (String nome, Site artigo) {
        this.nome = nome; 
        this.artigo = artigo;
    }

    @Override
    public void run() {
        try {
            Thread.sleep((long)(Math.random() * 1000));
            artigo.iniciarEscrita(nome);
            
            Thread.sleep(2000);

            artigo.terminarEscrita(nome);
        } catch (InterruptedException e) {
            e.printStackTrace(); 
        }
    }
}