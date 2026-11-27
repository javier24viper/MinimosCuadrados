package Ajuste_de_Funciones;

/**
 * Clase que implementa el calculo de Regresion Lineal Simple
 * utilizando el metodo de Minimos Cuadrados, incluyendo Pearson y R2.
 */
public class RegresionLineal {

    /**
     * Calcula la regresion y retorna los coeficientes (beta0, beta1, r, r2).
     *
     * @param x Arreglo con los valores independientes.
     * @param y Arreglo con los valores dependientes.
     * @return Arreglo double[] con los indicadores estadisticos {beta0, beta1, r, r2}.
     */
    public static double[] calcularMinimosCuadrados(double[] x, double[] y) {
        if (x == null || y == null || x.length != y.length || x.length == 0) {
            System.out.println("Error: Los arreglos deben tener el mismo tamano y no estar vacios.");
            return new double[] {0.0, 0.0, 0.0, 0.0};
        }

        int n = x.length;
        double sumX = 0.0, sumY = 0.0, sumX2 = 0.0, sumY2 = 0.0, sumXY = 0.0;

        // Acumulamos las sumatorias necesarias
        for (int i = 0; i < n; i++) {
            sumX += x[i];
            sumY += y[i];
            sumX2 += x[i] * x[i];
            sumY2 += y[i] * y[i];
            sumXY += x[i] * y[i];
        }

        double denomX = (n * sumX2) - (sumX * sumX);
        double denomY = (n * sumY2) - (sumY * sumY);

        if (denomX == 0.0) {
            System.out.println("Error: La varianza de X es cero; no es posible calcular la pendiente.");
            return new double[] {0.0, 0.0, 0.0, 0.0};
        }

        // Formulas oficiales de Minimos Cuadrados
        double beta1 = ((n * sumXY) - (sumX * sumY)) / denomX;
        double beta0 = (sumY - (beta1 * sumX)) / n;

        // Calculo del coeficiente de correlacion de Pearson (r) y determinacion (r2)
        double pearsonR = 0.0;
        double denominadorR = Math.sqrt(denomX * denomY);
        if (denominadorR != 0.0) {
            double numeradorR = (n * sumXY) - (sumX * sumY);
            pearsonR = numeradorR / denominadorR;
            // Evitar ligeros desbordamientos por punto flotante fuera de [-1, 1]
            pearsonR = Math.max(-1.0, Math.min(1.0, pearsonR));
        }

        double r2 = pearsonR * pearsonR;

        System.out.println("--- RESULTADOS DE MINIMOS CUADRADOS Y CORRELACION ---");
        System.out.printf("Sumatorias: n=%d, X=%.1f, Y=%.1f, X2=%.1f, Y2=%.1f, XY=%.1f%n",
                n, sumX, sumY, sumX2, sumY2, sumXY);
        System.out.printf("Pendiente (beta1): %.4f%n", beta1);
        System.out.printf("Ordenada al origen (beta0): %.4f%n", beta0);
        System.out.printf("Modelo obtenido: Y = %.4f + %.4f * X%n", beta0, beta1);
        System.out.printf("Coeficiente de Pearson (r): %.4f%n", pearsonR);
        System.out.printf("Coeficiente de Determinacion (r2): %.4f%n", r2);

        return new double[] {beta0, beta1, pearsonR, r2};
    }

    /**
     * Realiza una estimacion/prediccion evaluando el modelo con un valor de X.
     */
    public static double predecir(double beta0, double beta1, double xValor) {
        return beta0 + (beta1 * xValor);
    }
}