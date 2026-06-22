public class CalculosDiversosUtil {

    //Calcular área do quadrado
    public static double areaQuadrado(double lados) {
        double areaQuadrado = Math.pow(lados, 2);
        return areaQuadrado;
    }

    //Calcular área do Retangulo
    public static double areaRetangulo(double base, double altura) {
        double areaRetangulo =  base * altura;
        return areaRetangulo;
    }

    //Calcular área do Circulo
    public static double areaCirculo(double raio) {
        double pi = 3.1415;
        double areadCirculo =  pi * Math.pow(raio, 2);
        return areadCirculo;
    }
}
