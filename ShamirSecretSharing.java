import java.util.HashMap;
import java.util.Map;

public class ShamirSecretSharing {

    public static void main(String[] args) {
        // Assume parsed data (n, k, and points) are already available
        int n = 4; // Number of points
        int k = 3; // Minimum number of points needed to solve

        // Points given in the form (x, y)
        Map<Integer, Integer> points = new HashMap<>();
        points.put(1, 4);
        points.put(2, 7);
        points.put(3, 12);
        points.put(6, 11);

        // Calculate f(0) using Newton's Divided Differences
        int f0 = newtonsDividedDifferences(points, n);

        // Output the result
        System.out.println("f(0) (Constant term of the polynomial): " + f0);
    }

    /**
     * Perform Newton's Divided Differences to find the value of f(0)
     * @param points Map of x to y values, representing the points (x, y)
     * @param n The number of points
     * @return The value of f(0)
     */
    private static int newtonsDividedDifferences(Map<Integer, Integer> points, int n) {
        // Convert map to array for easier access
        int[] x = new int[n];
        int[] y = new int[n];

        int i = 0;
        for (Map.Entry<Integer, Integer> entry : points.entrySet()) {
            x[i] = entry.getKey();
            y[i] = entry.getValue();
            i++;
        }

        // Perform Newton's Divided Differences
        // First, create the divided difference table
        int[][] dividedDifferences = new int[n][n];

        // Fill in the first column (y-values)
        for (i = 0; i < n; i++) {
            dividedDifferences[i][0] = y[i];
        }

        // Now calculate the rest of the table
        for (int j = 1; j < n; j++) {
            for (i = 0; i < n - j; i++) {
                dividedDifferences[i][j] = dividedDifferences[i + 1][j - 1] - dividedDifferences[i][j - 1];
                dividedDifferences[i][j] /= (x[i + j] - x[i]);
            }
        }

        // Now, use the divided difference table to calculate f(0)
        int f0 = 0;
        int productTerm = 1; // This is (x - x_1)(x - x_2)..., but we want f(0)

        for (i = 0; i < n; i++) {
            f0 += dividedDifferences[0][i] * productTerm;
            productTerm *= 0 - x[i]; // This is the (x - x_i) term
        }

        return f0;
    }
}
