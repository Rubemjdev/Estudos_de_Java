import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner scan =  new Scanner(System.in);

        String nome;
        double n1;
        double n2;
        double n3;
        double media_Ponderada;
        int p1 = 2;
        int p2 = 3;
        int p3 = 5;


        System.out.println("Digie o seu nome: ");
        nome = scan.nextLine();

        System.out.println("Digita a nota 1:");
        n1 = scan.nextDouble();

        System.out.println("nota 2: ");
        n2 = scan.nextDouble();

        System.out.println("nota 3: ");
        n3 = scan.nextDouble();

        media_Ponderada = ((n1 * p1) + (n2 * p2) + (n3 * p3)) / (p1 + p2 + p3);

        System.out.printf("%s, sua média ponderada final foi:\n %.2f\n", nome, media_Ponderada);


    }
}
