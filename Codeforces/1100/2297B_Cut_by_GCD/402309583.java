// Codeforces: https://codeforces.com/contest/2297/B
// Problem: Cut by GCD
// Submission: https://codeforces.com/contest/2297/submission/402309583
// Language: Java 21
// Submitted: 2026-12-15T14:45:36.000Z
// Rating: 1100
import java.util.Scanner;

public class Main {
    static long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            if (a == b) {
                System.out.println(-1);
                continue;
            }
            long best = Long.MAX_VALUE;

            for (long i = 1; i * i <= a; i++) {
                if (a % i == 0) {
                    long c1 = i;
                    long c2 = a / i;
                    if (gcd(a, c1) != gcd(b, c1) && c1 < best) {
                        best = c1;
                    }
                    if (gcd(a, c2) != gcd(b, c2) && c2 < best) {
                        best = c2;
                    }
                }
            }

            for (long i = 1; i * i <= b; i++) {
                if (b % i == 0) {
                    long c1 = i;
                    long c2 = b / i;
                    if (gcd(a, c1) != gcd(b, c1) && c1 < best) {
                        best = c1;
                    }
                    if (gcd(a, c2) != gcd(b, c2) && c2 < best) {
                        best = c2;
                    }
                }
            }

            System.out.println(best);
        }
    }
}
