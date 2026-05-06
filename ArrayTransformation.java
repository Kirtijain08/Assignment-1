import java.util.*;

public class ArrayTransformation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long[] A = new long[n];

        for (int i = 0; i < n; i++) {
            A[i] = sc.nextLong();
        }

        long K = sc.nextLong();

        // Step 1: Check feasibility
        for (int i = 1; i < n; i++) {
            if ((A[i] - A[0]) % K != 0) {
                System.out.println(-1);
                return;
            }
        }

        // Step 2: Normalize
        long[] B = new long[n];
        for (int i = 0; i < n; i++) {
            B[i] = A[i] / K;
        }

        // Step 3: Sort
        Arrays.sort(B);

        // Step 4: Median
        long median = B[n / 2];

        // Step 5: Count operations
        long operations = 0;
        for (int i = 0; i < n; i++) {
            operations += Math.abs(B[i] - median);
        }

        System.out.println(operations);
    }
}