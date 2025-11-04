import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);
        Scanner scan = new Scanner(System.in);

        double saldo = 1000.00;
        double deposito;
        double saque;
        int opcao;

        System.out.println("Escolha a operação desejada: ");

        do {
            System.out.println("1 - Deposito");
            System.out.println("2 - Saque");
            System.out.println("3 - Saldo");
            System.out.println("4 - Sair");
            System.out.println("Opção Desejada: ");
            System.out.println();
            opcao = scan.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Valor a Depositar: ");
                    deposito = scan.nextDouble();
                    saldo = saldo + deposito;
                    break;

                case 2:
                    System.out.println("Valor a Sacar: ");
                    saque = scan.nextDouble();
                    if (saldo < saque) {
                        System.out.println("Saque superior ao Saldo em Conta!");
                        System.out.println();
                    } else {
                        saldo = saldo - saque;
                        System.out.println("Voce Sacou R$ " + saque);
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Seu Saldo Atual é: " + saldo);
                    System.out.println();
                    break;

                default:
                    if (opcao != 4) {
                        System.out.println("Opcao Inválida");
                        System.out.println();
                    }
                    break;
            }
        } while (opcao != 0 && opcao < 4);
        
        System.out.println("Fim de Transação, Volte Sempre!");
        scan.close();
    }
}
