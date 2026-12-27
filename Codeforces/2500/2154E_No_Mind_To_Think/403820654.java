// Codeforces: https://codeforces.com/contest/2154/E
// Problem: No Mind To Think
// Submission: https://codeforces.com/contest/2154/submission/403820654
// Language: Java 21
// Submitted: 2026-12-27T14:12:41.000Z
// Rating: 2500
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            Arrays.sort(a);
            long[] p = new long[n + 1];
            for (int i = 0; i < n; i++) p[i + 1] = p[i] + a[i];
            long best = 0;
            for (int q = 1; q <= n; q++) {
                long v = a[q - 1];
                int l = 0, r = Math.min(q - 1, n - q);
                while (l < r) {
                    int h = (l + r + 1) / 2;
                    int c = (int) Math.min(h * k, q - 1);
                    int d = (int) Math.min((h - 1) * k, q - 1);
                    if ((c - d) * v - p[c] + p[d] > a[q + h - 1] - v) l = h;
                    else r = h - 1;
                }
                int c = (int) Math.min(l * k, q - 1);
                best = Math.max(best, (c + l) * v - p[c] - p[q + l] + p[q]);
            }
            System.out.println(p[n] + best);
        }
    }
}
