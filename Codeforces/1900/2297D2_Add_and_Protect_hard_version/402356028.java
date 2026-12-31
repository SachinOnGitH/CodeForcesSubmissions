// Codeforces: https://codeforces.com/contest/2297/D2
// Problem: Add and Protect (hard version)
// Submission: https://codeforces.com/contest/2297/submission/402356028
// Language: Java 21
// Submitted: 2026-12-15T16:24:38.000Z
// Rating: 1900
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

    static long inverse(long a, long mod) {
        long g0 = mod, g1 = a;
        long x0 = 0, x1 = 1;
        while (g1 != 0) {
            long q = g0 / g1;
            long t = g0 - q * g1;
            g0 = g1;
            g1 = t;
            t = x0 - q * x1;
            x0 = x1;
            x1 = t;
        }
        x0 %= mod;
        if (x0 < 0) {
            x0 += mod;
        }
        return x0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();
            long[] a = new long[n];
            long sumA = 0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
                sumA += a[i];
            }

            long g = gcd(n - 1, m);
            long full = (long) n * (m - 1);
            long r = ((full - sumA) % g + g) % g;
            System.out.println(full - r);

            long[] e = new long[n];
            long sumE = 0;
            for (int i = 0; i < n; i++) {
                long target = m - 1;
                if (i == 0) {
                    target -= r;
                }
                e[i] = ((target - a[i]) % m + m) % m;
                sumE += e[i];
            }

            long mg = m / g;
            long s = 0;
            if (mg > 1) {
                long left = ((n - 1) / g) % mg;
                long right = (sumE / g) % mg;
                s = right * inverse(left, mg) % mg;
            }

            for (int i = 0; i < n; i++) {
                long c = ((s - e[i]) % m + m) % m;
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }
}
