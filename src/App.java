import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite um número para saber se ele é par ou impar:");
        int num = scan.nextInt();
        if (num % 2 == 0) {
            System.out.printf("O número %d é par", num);
        }else{
            System.out.printf("O número %d é impar", num);
        }
        
    }
}
