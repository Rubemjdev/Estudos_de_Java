import java.util.Locale;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scan = new Scanner(System.in);
        //calcular a área do quadrado, retangulo e circulo

        System.out.println("Calcular quadrado: ");
        System.out.println("Valor do lado: ");
        double lado = scan.nextDouble();
        System.out.printf("A área do quadrado é: %.2f\n", CalculosDiversosUtil.areaQuadrado(lado));

        System.out.println("Calcular retangulo: ");
        System.out.println("Valor do base: ");
        double base = scan.nextDouble();
        System.out.println("Valor do altura: ");
        double altura = scan.nextDouble();

        System.out.printf("A área do retangulo é: %.2f\n",  CalculosDiversosUtil.areaRetangulo(base, altura));



        System.out.println("Calcular area do círculo: ");
        System.out.println("Valor do raio: ");
        double raio =  scan.nextDouble();

        System.out.printf("A área do círculo é: %.2f\n",  CalculosDiversosUtil.areaCirculo(raio));
    }
}
