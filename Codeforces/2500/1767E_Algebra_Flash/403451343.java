// Codeforces: https://codeforces.com/contest/1767/E
// Problem: Algebra Flash
// Submission: https://codeforces.com/contest/1767/submission/403451343
// Language: Java 21
// Submitted: 2026-12-24T14:10:51.000Z
// Rating: 2500
import java.util.*;
public class Main {
    static long[] g = new long[40], x = new long[40];
    static long solve(long mask) {
        int v = -1, d = 0;
        long sum = 0;
        for (long s = mask; s > 0; s &= s - 1) {
            int i = Long.numberOfTrailingZeros(s);
            sum += x[i];
            int k = Long.bitCount(g[i] & mask);
            if (k > d) {
                d = k;
                v = i;
            }
        }
        if (v < 0) return sum;
        long rest = mask & ~(1L << v);
        return Math.max(solve(rest), x[v] + solve(rest & ~g[v]));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] c = new int[n];
        for (int i = 0; i < n; i++) c[i] = sc.nextInt() - 1;
        long mask = (1L << m) - 1, total = 0;
        mask &= ~(1L << c[0]) & ~(1L << c[n - 1]);
        for (int i = 1; i < n; i++) {
            int a = c[i - 1], b = c[i];
            g[a] |= 1L << b;
            g[b] |= 1L << a;
            if (a == b) mask &= ~(1L << a);
        }
        for (int i = 0; i < m; i++) {
            x[i] = sc.nextInt();
            total += x[i];
        }
        System.out.println(total - solve(mask));
    }
}
