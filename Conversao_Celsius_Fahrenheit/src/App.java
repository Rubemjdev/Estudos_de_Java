import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner scan = new Scanner(System.in);

        double tempCelsius;
        double tempFahrenheit;

        System.out.println("Digite a temperatura em C°");
        tempCelsius = scan.nextDouble();

        tempFahrenheit = ((9 * tempCelsius) + 160) / 5;
        System.out.printf("A temperatura equivalente em Fahrenheit é:\n %.2f°\n", tempFahrenheit);
    }
}
