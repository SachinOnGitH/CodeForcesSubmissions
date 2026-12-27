// Codeforces: https://codeforces.com/contest/1778/E
// Problem: The Tree Has Fallen!
// Submission: https://codeforces.com/contest/1778/submission/403800380
// Language: Java 21
// Submitted: 2026-12-27T10:18:38.000Z
// Rating: 2500
import java.util.*;
import java.io.*;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static int read() {
        return Integer.parseInt(sc.next());
    }
    static void add(int[] b, int x) {
        while (x > 0) {
            int i = 31 - Integer.numberOfLeadingZeros(x);
            if (b[i] == 0) {
                b[i] = x;
                b[30]++;
                return;
            }
            x ^= b[i];
        }
    }
    static void merge(int[] b, int[] c) {
        if (b[30] == 0) System.arraycopy(c, 0, b, 0, 31);
        else
            for (int i = 0; i < 30 && b[30] < 30; i++)
                if (c[i] > 0) add(b, c[i]);
    }
    public static void main(String[] args) {
        PrintWriter out = new PrintWriter(System.out);
        for (int t = read(); t > 0; t--) {
            int n = read();
            int[] a = new int[n + 1], head = new int[n + 1], next = new int[2 * n], to = new int[2 * n], deg = new int[n + 1];
            for (int i = 1; i <= n; i++) a[i] = read();
            for (int e = 2; e < 2 * n; e++) {
                int u = read(), v = read();
                to[e] = v;
                next[e] = head[u];
                head[u] = e++;
                to[e] = u;
                next[e] = head[v];
                head[v] = e;
                deg[u]++;
                deg[v]++;
            }
            int[] par = new int[n + 1], tin = new int[n + 1], size = new int[n + 1], order = new int[n], stack = new int[n];
            int[] first = new int[n + 1], cnt = new int[n + 1], kid = new int[2 * n];
            for (int i = 2; i <= n; i++) first[i] = first[i - 1] + deg[i - 1];
            int top = 0, time = 0;
            stack[top++] = 1;
            while (top > 0) {
                int v = stack[--top];
                tin[v] = time;
                order[time++] = v;
                if (v > 1) kid[first[par[v]] + cnt[par[v]]++] = v;
                for (int e = head[v]; e > 0; e = next[e]) {
                    int u = to[e];
                    if (u != par[v]) {
                        par[u] = v;
                        stack[top++] = u;
                    }
                }
            }
            int[][] down = new int[n + 1][31], up = new int[n + 1][31];
            for (int i = n - 1; i >= 0; i--) {
                int v = order[i];
                size[v]++;
                size[par[v]] += size[v];
                add(down[v], a[v]);
                merge(down[par[v]], down[v]);
            }
            int[] pre = new int[31], suf = new int[31];
            for (int v : order) {
                if (cnt[v] == 0) continue;
                System.arraycopy(up[v], 0, pre, 0, 31);
                add(pre, a[v]);
                for (int i = first[v]; i < first[v] + cnt[v]; i++) {
                    int c = kid[i];
                    System.arraycopy(pre, 0, up[c], 0, 31);
                    merge(pre, down[c]);
                }
                Arrays.fill(suf, 0);
                for (int i = first[v] + cnt[v] - 1; i >= first[v]; i--) {
                    int c = kid[i];
                    merge(up[c], suf);
                    merge(suf, down[c]);
                }
            }
            for (int q = read(); q > 0; q--) {
                int r = read(), v = read();
                int[] b = down[v];
                if (r == v) b = down[1];
                else if (tin[r] > tin[v] && tin[r] < tin[v] + size[v]) {
                    int lo = first[v], hi = first[v] + cnt[v] - 1;
                    while (lo < hi) {
                        int mid = (lo + hi + 1) / 2;
                        if (tin[kid[mid]] <= tin[r]) lo = mid;
                        else hi = mid - 1;
                    }
                    b = up[kid[lo]];
                }
                int res = 0;
                for (int i = 29; i >= 0; i--) res = Math.max(res, res ^ b[i]);
                out.println(res);
            }
        }
        out.close();
    }
}
