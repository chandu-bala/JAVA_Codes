import java.util.*;

public class Binarymanip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = 1292728762; // Input long value
        System.out.println(helper(n));
        // sum of all powers of 2 that make up n
    }

    static long helper(long n) {
        if (n == 0) {
            return 0;
        }
        long b = 1;
        // Find the largest power of 2 less than or equal to n
        while ((b << 1) <= n) {
            b = b << 1;
        }
        // Recursive call with modified n
        return helper(n - b) + b; // Subtract b from n to reduce the problem size
    }
}
