// Codeforces: https://codeforces.com/contest/2305/G1
// Problem: Leaf Fall and a Bird (Easy Version)
// Submission: https://codeforces.com/contest/2305/submission/403482501
// Language: Java 21
// Submitted: 2026-12-24T15:21:25.000Z
// Rating: 1700
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = s.nextInt();
            int[] head = new int[n], nxt = new int[2 * n], to = new int[2 * n];
            int m = 1;
            for (int i = 1; i < n; i++) {
                int u = s.nextInt() - 1, v = s.nextInt() - 1;
                to[m] = v;
                nxt[m] = head[u];
                head[u] = m++;
                to[m] = u;
                nxt[m] = head[v];
                head[v] = m++;
            }
            int[] q = new int[n], p = new int[n], sz = new int[n];
            int[] down = new int[n], bad = new int[n], tot = new int[n], res = new int[n];
            p[0] = -1;
            int r = 1;
            for (int i = 0; i < n; i++) {
                int v = q[i];
                sz[v] = 1;
                for (int e = head[v]; e > 0; e = nxt[e]) {
                    int u = to[e];
                    if (u != p[v]) {
                        p[u] = v;
                        q[r++] = u;
                    }
                }
            }
            for (int i = n - 1; i > 0; i--) {
                int c = q[i], v = p[c];
                sz[v] += sz[c];
                down[v] += bad[c] == 0 && a[c] < a[v] ? sz[c] : down[c];
                bad[v] += bad[c] + (a[c] >= a[v] ? 1 : 0);
            }
            res[0] = down[0];
            tot[0] = bad[0];
            int best = res[0], cnt = 1;
            for (int i = 1; i < n; i++) {
                int c = q[i], v = p[c];
                int w = a[c] >= a[v] ? 1 : 0;
                int g = bad[c] == 0 && a[c] < a[v] ? sz[c] : down[c];
                boolean full = a[v] < a[c] && tot[v] - w - bad[c] == 0;
                res[c] = down[c] + (full ? n - sz[c] : res[v] - g);
                tot[c] = tot[v] - w + (a[v] >= a[c] ? 1 : 0);
                if (res[c] > best) {
                    best = res[c];
                    cnt = 1;
                } else if (res[c] == best) {
                    cnt++;
                }
            }
            System.out.println(cnt);
        }
    }
}
