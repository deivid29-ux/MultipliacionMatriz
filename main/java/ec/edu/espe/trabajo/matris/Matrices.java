
package ec.edu.espe.trabajo.Matris;
public class Matrices {

    public static int[][] multiplicar(int[][] A, int[][] B, int n) {

        int[][] R = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                R[i][j] = 0;

                for (int k = 0; k < n; k++) {
                    R[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return R;
    }
}