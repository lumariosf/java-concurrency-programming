public class Aluno implements  Runnable {
    private String nome; 
    private Restaurante restaurante; 

    public Aluno (String nome, Restaurante restaurante) {
        this.nome = nome; 
        this.restaurante = restaurante; 
    }

    @Override
    public void run() {
        System.out.println(nome + " chegou no restaurante.");

        try {
            restaurante.mesas.acquire(); 
            long inicio = System.currentTimeMillis();
            System.out.println(nome + " sentou na mesa.");

            // tempo dele comendo
            Thread.sleep((long)(Math.random() * 2000) + 1000);

            long fim = System.currentTimeMillis(); 
            long tempo = fim - inicio; 

            System.out.println(nome + " liberou a mesa. Ficou " + tempo/1000.0 + "s");
            restaurante.mesas.release(); 
        } catch (InterruptedException e) {
            e.printStackTrace(); 
        }
    }
}