import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in); 

        System.out.print("Quantos alunos? (mínimo 30): ");
        int numAlunos = scanner.nextInt();

        if (numAlunos < 30) {
            System.out.println("Mínimo de 30 alunos!");
            return;
        }

        Restaurante restaurante = new Restaurante(); 
        Thread[] threads = new Thread[numAlunos]; 

        for (int i = 0; i < numAlunos; i++) {
            threads[i] = new Thread(new Aluno("Aluno " + (i + 1), restaurante)); 
            threads[i].start();
        }

        for (int i = 0; i < numAlunos; i++) {
            threads[i].join();
        }

        scanner.close();
    }
}