

public class Solution {
    public static int smallestMissingPositive(int[] A) {

        int N = A.length;

        // Arreglo para marcar presencia
        boolean[] present = new boolean[N + 1];

        // Marcar números positivos dentro del rango
        for (int num : A) {
            if (num > 0 && num <= N) {
                present[num] = true;
            }
        }

        // Buscar el primer número faltante
        for (int i = 1; i <= N; i++) {
            if (!present[i]) {
                return i;
            }
        }

        // Si todos están presentes
        return N + 1;
    }
}
