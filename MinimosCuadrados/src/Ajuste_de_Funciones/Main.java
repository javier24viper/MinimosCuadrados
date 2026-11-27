package Ajuste_de_Funciones;

public class Main {
    public static void main(String[] args) {
        double[] x = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] y = {2.1, 4.0, 5.9, 8.1, 10.0};

        double[] resultados = RegresionLineal.calcularMinimosCuadrados(x, y);

        double beta0 = resultados[0];
        double beta1 = resultados[1];
        double xPrueba = 6.0;
        double prediccion = RegresionLineal.predecir(beta0, beta1, xPrueba);

        System.out.printf("Prediccion para X = %.1f -> Y = %.4f%n", xPrueba, prediccion);
    }
}