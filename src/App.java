// Mauricio Cosme Abraham Lavin
// RA: 1261937575

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int s = 0, n;

        do {
            System.out.print("Digite um número inteiro (0 para sair): ");
            n = sc.nextInt();
            s += n;
        } while (n != 0);
        System.out.println("Soma dos números digitados: " + s);

        sc.close();
        
    }
}
