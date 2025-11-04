import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);

        String senhaCadastrada;
        String senhaDigitada;
        int tentativa = 3;

        System.out.println("Olá, este programa é um testador de senha");
        System.out.println("Entre com a senha do cartão a ser Cadastrada: ");
        senhaCadastrada = scan.nextLine();

        while (tentativa > 0) {
            System.out.println("Digite a senha do cartão: ");
            senhaDigitada = scan.nextLine();
            if(senhaCadastrada.equals(senhaDigitada)) {
                System.out.println("Senha conferida com sucesso!");
                System.out.println("Seu cartão foi liberado!");
                break;
            } else {
                System.out.println("Senha Incorreta!");
                tentativa--;
                System.out.println("tentativas restantes: " + tentativa);
                System.out.println();
            }
        }
        scan.close();
    }
}
