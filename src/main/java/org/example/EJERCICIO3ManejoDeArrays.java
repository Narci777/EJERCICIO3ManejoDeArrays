import java.util.InputMismatchException;

public class EJERCICIO3ManejoDeArrays {

    public static void main(String[] args) {

        try {

            int[] numeros = {10, 25, 8,49, 12, 33, 17, 9, 41, 6};

            System.out.println("--- ARRAY ORIGINAL ---");
            for (int n : numeros) {
                System.out.print(n + " ");
            }

            // ORDENAR EL ARRAY
            for (int i = 0; i < numeros.length - 1; i++) {
                for (int j = 0; j < numeros.length - 1 - i; j++) {
                    if (numeros[j] > numeros[j + 1]) {
                        int temp = numeros[j];
                        numeros[j] = numeros[j + 1];
                        numeros[j + 1] = temp;
                    }
                }
            }

            System.out.println("\n\n--- ARRAY ORDENADO ---");
            for (int n : numeros) {
                System.out.print(n + " ");
            }

        } catch (NullPointerException e) {
            System.out.println("Error: El array no está inicializado.");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }

    }
}
