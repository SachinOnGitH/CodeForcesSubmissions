// Codeforces: https://codeforces.com/contest/2117/H
// Problem: Incessant Rain
// Submission: https://codeforces.com/contest/2117/submission/403424137
// Language: Java 21
// Submitted: 2026-12-24T08:35:36.000Z
// Rating: 2500
import java.util.*;
import java.io.*;
public class Main {
    static int INF = 1000000000;
    static int N;
    static int[] off, size, sum, mx, mn, best, top;
    static void set(int x, int k, int p, boolean on) {
        int o = off[x];
        int v = size[x] + k;
        sum[o + v] = on ? 2 : 0;
        mx[o + v] = on ? 2 - p : -INF;
        mn[o + v] = on ? -p : INF;
        best[o + v] = on ? 2 : -INF;
        for (v /= 2; v > 0; v /= 2) {
            int c = o + v;
            int l = o + 2 * v;
            int r = l + 1;
            sum[c] = sum[l] + sum[r];
            mx[c] = Math.max(mx[l], sum[l] + mx[r]);
            mn[c] = Math.min(mn[l], sum[l] + mn[r]);
            best[c] = Math.max(Math.max(best[l], best[r]), sum[l] + mx[r] - mn[l]);
        }
        int u = N + x;
        top[u] = best[o + 1];
        for (u /= 2; u > 0; u /= 2) {
            top[u] = Math.max(top[2 * u], top[2 * u + 1]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int q = sc.nextInt();
            int m = n + q;
            int[] val = new int[m];
            int[] pos = new int[m];
            for (int i = 0; i < m; i++) {
                pos[i] = i < n ? i + 1 : sc.nextInt();
                val[i] = sc.nextInt();
            }
            int[] head = new int[n + 1];
            int[] next = new int[m];
            Arrays.fill(head, -1);
            for (int i = 0; i < m; i++) {
                next[i] = head[pos[i]];
                head[pos[i]] = i;
            }
            int[] count = new int[n + 1];
            int[] last = new int[n + 1];
            int[] idx = new int[m];
            for (int p = 1; p <= n; p++) {
                for (int e = head[p]; e >= 0; e = next[e]) {
                    int x = val[e];
                    if (last[x] != p) {
                        last[x] = p;
                        count[x]++;
                    }
                    idx[e] = count[x] - 1;
                }
            }
            off = new int[n + 1];
            size = new int[n + 1];
            int total = 0;
            for (int x = 1; x <= n; x++) {
                size[x] = 1;
                while (size[x] < count[x]) {
                    size[x] *= 2;
                }
                off[x] = total;
                total += 2 * size[x];
            }
            sum = new int[total];
            mx = new int[total];
            mn = new int[total];
            best = new int[total];
            Arrays.fill(mx, -INF);
            Arrays.fill(mn, INF);
            Arrays.fill(best, -INF);
            N = 1;
            while (N <= n) {
                N *= 2;
            }
            top = new int[2 * N];
            Arrays.fill(top, -INF);
            int[] cur = new int[n + 1];
            for (int i = 0; i < n; i++) {
                cur[i + 1] = i;
                set(val[i], idx[i], i + 1, true);
            }
            for (int i = n; i < m; i++) {
                int p = pos[i];
                int old = cur[p];
                set(val[old], idx[old], p, false);
                set(val[i], idx[i], p, true);
                cur[p] = i;
                out.print((top[1] - 1) / 2 + " ");
            }
            out.println();
        }
        out.close();
    }
}
