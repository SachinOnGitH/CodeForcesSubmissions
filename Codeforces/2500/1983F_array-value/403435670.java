// Codeforces: https://codeforces.com/contest/1983/F
// Problem: array-value
// Submission: https://codeforces.com/contest/1983/submission/403435670
// Language: Java 21
// Submitted: 2026-12-24T10:53:03.000Z
// Rating: 2500
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int t = sc.nextInt(); t > 0; t--) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            int[][] next = new int[30 * n + 2][2];
            int[] last = new int[30 * n + 2];
            int cnt = 1, ans = 0;
            for (int bit = 29; bit >= 0; bit--) {
                int x = ans | (1 << bit);
                long total = 0;
                int best = 0;
                Arrays.fill(last, 0);
                for (int i = 0; i < n; i++) {
                    int u = 1;
                    for (int j = 29; j >= 0 && u > 0; j--) {
                        int c = (a[i] >> j) & 1;
                        if (((x >> j) & 1) == 1) {
                            best = Math.max(best, last[next[u][c]]);
                            u = next[u][c ^ 1];
                        } else {
                            u = next[u][c];
                        }
                    }
                    total += best;
                    u = 1;
                    for (int j = 29; j >= 0; j--) {
                        int c = (a[i] >> j) & 1;
                        if (next[u][c] == 0) next[u][c] = ++cnt;
                        u = next[u][c];
                        last[u] = i + 1;
                    }
                }
                if (total < k) ans = x;
            }
            System.out.println(ans);
        }
    }
}
