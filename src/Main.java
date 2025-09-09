import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random= new Random();
        int numero;
        for(int i=0; i<=100; i++) {
            numero = random.nextInt((200 - 1) + 1) + 1;
            System.out.println("numero" + (i + 1) + "," + numero);
        }
    }
}
