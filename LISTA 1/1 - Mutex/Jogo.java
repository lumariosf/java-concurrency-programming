import java.util.concurrent.locks.ReentrantLock;

public class Jogo {
    String nomeA = "A"; 
    String nomeB = "B"; 
    int tampinhaA = 5; 
    int tampinhaB = 5; 
    boolean acabou = false; 
    ReentrantLock mutex = new ReentrantLock(); 
}