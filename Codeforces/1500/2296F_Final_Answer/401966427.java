// Codeforces: https://codeforces.com/contest/2296/F
// Problem: Final Answer
// Submission: https://codeforces.com/contest/2296/submission/401966427
// Language: Java 21
// Submitted: 2026-12-13T08:57:41.000Z
// Rating: 1500
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            long[] a = new long[n];
            long total = 0;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
                total += a[i];
            }

            Arrays.sort(a);   // ascending, so the largest is a[n-1]
            long largest = a[n - 1];

            long best = 0;
            long sum = 0;

            // team A names the j largest options
            for (int j = 1; j <= n && j <= k; j++) {
                sum += a[n - j];

                // largest option left for team B (0 if none is left)
                long left = (j < n) ? a[n - j - 1] : 0;

                // the extra players all pick the largest option
                long value = sum + (k - j) * largest - k * left;
                best = Math.max(best, value);
            }

            System.out.printf("%.12f%n", (double) best / total);
        }

        sc.close();
    }
}
