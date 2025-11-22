import java.util.Scanner;

public class minope {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input
        int N = scanner.nextInt(); // Size of arrays A and B
        int[] A = new int[N];
        int[] B = new int[N];
        
        for (int i = 0; i < N; i++) {
            A[i] = scanner.nextInt(); // Elements of array A
        }
        for (int i = 0; i < N; i++) {
            B[i] = scanner.nextInt(); // Elements of array B
        }
        
        // Calculate minimum number of operations
        int minOperations = minOperations(N, A, B);
        
        // Output
        System.out.println(minOperations);
        
        scanner.close();
    }
    
    public static int minOperations(int N, int[] A, int[] B) {
        int minOperations = 0;
        
        // Find the minimum element among both arrays
        int minElementA = Integer.MAX_VALUE;
        int minElementB = Integer.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            minElementA = Math.min(minElementA, A[i]);
            minElementB = Math.min(minElementB, B[i]);
        }
        
        // Calculate total operations needed to make all elements equal to the minimum element
        for (int i = 0; i < N; i++) {
            minOperations += Math.max(A[i] - minElementA, B[i] - minElementB);
        }
        
        return minOperations;
    }
}