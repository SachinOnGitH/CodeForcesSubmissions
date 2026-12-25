// Codeforces: https://codeforces.com/contest/1737/E
// Problem: Ela Goes Hiking
// Submission: https://codeforces.com/contest/1737/submission/403608729
// Language: Java 21
// Submitted: 2026-12-25T14:55:01.000Z
// Rating: 2500
import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        long mod = 1000000007;
        for (int t = sc.nextInt(); t > 0; t--) {
            int n = sc.nextInt();
            long[] g = new long[n + 1], suf = new long[n + 2];
            for (int s = n; s > 0; s--) {
                g[s] = s == n ? 1 : (suf[s + 1] - suf[Math.min(2 * s - 1, n) + 1] + mod) % mod;
                suf[s] = (suf[s + 1] + g[s]) % mod;
            }
            long inv = 1, pow = 1;
            for (int i = 1; i < n; i++) inv = inv * ((mod + 1) / 2) % mod;
            for (int i = 1; i <= n; i++) {
                if (i % 2 == 0) pow = pow * 2 % mod;
                out.println(pow * g[i] % mod * inv % mod);
            }
        }
        out.close();
    }
}
