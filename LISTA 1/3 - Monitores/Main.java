import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in); 

        System.out.print("Quantos escritores? (mínimo 3): "); 
        int numEscritores = scanner.nextInt(); 

        if (numEscritores < 3) {
            System.out.println("Mínimo de 3 escritores!"); 
            return; 
        }

        System.out.print("Quantos leitores? (mínimo 3): "); 
        int numLeitores = scanner.nextInt(); 

        if (numLeitores < 3) {
            System.out.println("Mínimo de 3 leitores!"); 
            return; 
        }

        Site artigo = new Site();
        Thread[] threadsL = new Thread[numLeitores];

        for (int i = 0; i < numLeitores; i++) {
            threadsL[i] = new Thread(new Leitor("Leitor " + (i + 1), artigo)); 
            threadsL[i].start();
        } 

        Thread[] threadsE = new Thread[numEscritores];

        for (int i = 0; i < numEscritores; i++) {
            threadsE[i] = new Thread(new Escritor("Escritor " + (i + 1), artigo)); 
            threadsE[i].start();
        } 

        for (int i = 0; i < numLeitores; i++) {
            threadsL[i].join();
        } 

        for (int i = 0; i < numEscritores; i++) {
            threadsE[i].join();
        } 

        scanner.close(); 
    }
}