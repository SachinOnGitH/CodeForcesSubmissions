// Codeforces: https://codeforces.com/contest/2305/G2
// Problem: Leaf Fall and a Bird (Hard Version)
// Submission: https://codeforces.com/contest/2305/submission/403490095
// Language: Java 21
// Submitted: 2026-12-24T15:33:17.000Z
// Rating: 1800
import java.util.Scanner;
public class Main {
    static int n, cnt;
    static int[] a, head, nxt, to, sz, down, bad, tot, res;
    public static void main(String[] args) {
        new Thread(null, Main::solve, "x", 1 << 28).start();
    }
    static void solve() {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            n = sc.nextInt();
            a = new int[n + 1];
            head = new int[n + 1];
            nxt = new int[2 * n];
            to = new int[2 * n];
            sz = new int[n + 1];
            down = new int[n + 1];
            bad = new int[n + 1];
            tot = new int[n + 1];
            res = new int[n + 1];
            cnt = 0;
            for (int i = 1; i <= n; i++) a[i] = sc.nextInt();
            for (int i = 1; i < n; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                add(u, v);
                add(v, u);
            }
            dfs(1, 0);
            res[1] = down[1];
            tot[1] = bad[1];
            reroot(1, 0);
            for (int i = 1; i <= n; i++) System.out.print(n - res[i] + " ");
            System.out.println();
        }
    }
    static void add(int u, int v) {
        to[++cnt] = v;
        nxt[cnt] = head[u];
        head[u] = cnt;
    }
    static void dfs(int v, int p) {
        sz[v] = 1;
        for (int e = head[v]; e > 0; e = nxt[e]) {
            int u = to[e];
            if (u == p) continue;
            dfs(u, v);
            sz[v] += sz[u];
            down[v] += bad[u] == 0 && a[u] < a[v] ? sz[u] : down[u];
            bad[v] += bad[u] + (a[u] >= a[v] ? 1 : 0);
        }
    }
    static void reroot(int v, int p) {
        for (int e = head[v]; e > 0; e = nxt[e]) {
            int u = to[e];
            if (u == p) continue;
            int gain = bad[u] == 0 && a[u] < a[v] ? sz[u] : down[u];
            int rest = tot[v] - bad[u] - (a[u] >= a[v] ? 1 : 0);
            int up = rest == 0 && a[v] < a[u] ? n - sz[u] : res[v] - gain;
            res[u] = down[u] + up;
            tot[u] = bad[u] + rest + (a[v] >= a[u] ? 1 : 0);
            reroot(u, v);
        }
    }
}
