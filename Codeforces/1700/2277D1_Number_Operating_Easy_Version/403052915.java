// Codeforces: https://codeforces.com/contest/2277/D1
// Problem: Number Operating (Easy Version)
// Submission: https://codeforces.com/contest/2277/submission/403052915
// Language: Java 21
// Submitted: 2026-12-21T10:53:00.000Z
// Rating: 1700
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long MOD = 998244353L;
        int t = sc.nextInt();
        while (t-- > 0) {
            long l = sc.nextLong();
            long r = sc.nextLong();
            long sum = 0;
            for (long i = l; i <= r; i++) {
                long n = i;
                long total = 0;
                long best = Long.MAX_VALUE;
                if (n == 0) {
                    best = 0;
                }
                while (n > 0) {
                    int j = 1;
                    while ((1L << (j + 1)) - 1 <= n) j++;

                    int k = 1;
                    while ((1L << k) - 1 < n) k++;
                    long overshoot = total + k + ((1L << k) - 1 - n);
                    best = Math.min(best, overshoot);

                    long m = n - ((1L << j) - 1);
                    if (m == 0) {
                        best = Math.min(best, total + j);
                        break;
                    }
                    if (j == 1) break;

                    total = total + j + 1;
                    n = m + 1;
                }
                sum = (sum + best) % MOD;
            }
            System.out.println(sum);
        }
    }
}
