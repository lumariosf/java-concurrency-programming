import java.util.concurrent.Semaphore;

public class Restaurante {
    Semaphore mesas = new Semaphore(20); 
}