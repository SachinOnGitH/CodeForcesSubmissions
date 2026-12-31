// Codeforces: https://codeforces.com/contest/2292/D
// Problem: Unexpected Precipitation
// Submission: https://codeforces.com/contest/2292/submission/400033497
// Language: Java 21
// Submitted: 2026-11-27T15:13:56.000Z
// Rating: 1200
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long[] x = new long[n];
            long[] y = new long[n];

            for (int i = 0; i < n; i++) {
                x[i] = sc.nextLong();
            }
            for (int i = 0; i < n; i++) {
                y[i] = sc.nextLong();
            }

            long sunnyLeft = 0;
            long aubreyLeft = 0;

            for (int i = n - 1; i >= 0; i--) {
                long a = x[i] - y[i];

                long newSunnyLeft = Math.max(a + sunnyLeft, aubreyLeft);
                long newAubreyLeft = Math.min(-a + aubreyLeft, sunnyLeft);

                sunnyLeft = newSunnyLeft;
                aubreyLeft = newAubreyLeft;
            }

            if (sunnyLeft > 0) {
                System.out.println("Sunny");
            } else if (sunnyLeft < 0) {
                System.out.println("Aubrey");
            } else {
                System.out.println("Draw");
            }
        }
    }
}
