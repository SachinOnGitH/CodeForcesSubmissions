// Codeforces: https://codeforces.com/contest/2140/E2
// Problem: Prime Gaming (Hard Version)
// Submission: https://codeforces.com/contest/2140/submission/403811537
// Language: Java 21
// Submitted: 2026-12-27T12:26:20.000Z
// Rating: 2500
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long M = 1000000007;
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();
            int[] c = new int[k];
            for (int i = 0; i < k; i++) c[i] = sc.nextInt() - 1;
            boolean[] win = {false, true};
            for (int len = 2; len <= n; len++) {
                boolean alice = (n - len) % 2 == 0;
                boolean[] cur = new boolean[1 << len];
                for (int s = 0; s < 1 << len; s++) {
                    boolean v = !alice;
                    for (int i = 0; i < k && c[i] < len && v != alice; i++) {
                        int p = c[i];
                        v = win[s & (1 << p) - 1 | s >> p + 1 << p];
                    }
                    cur[s] = v;
                }
                win = cur;
            }
            long[] cnt = new long[n + 1];
            for (int s = 0; s < 1 << n; s++) {
                if (win[s]) cnt[Integer.bitCount(s)]++;
            }
            long res = 0;
            long[] pw = new long[n + 1];
            pw[0] = 1;
            for (int x = 1; x <= m; x++) {
                for (int j = 1; j <= n; j++) pw[j] = pw[j - 1] * x % M;
                long q = 1;
                for (int j = n; j >= 0; j--) {
                    res = (res + cnt[j] * pw[j] % M * q) % M;
                    q = q * (m - x) % M;
                }
            }
            System.out.println(res);
        }
    }
}
