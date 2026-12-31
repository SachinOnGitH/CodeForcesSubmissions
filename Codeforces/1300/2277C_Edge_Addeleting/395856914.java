// Codeforces: https://codeforces.com/contest/2277/C
// Problem: Edge Addeleting
// Submission: https://codeforces.com/contest/2277/submission/395856914
// Language: Java 21
// Submitted: 2026-10-24T12:21:04.000Z
// Rating: 1300
import java.util.*;
import java.io.*;

public class Main24 {
    static BufferedReader br;
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
    }

    static int ni() throws IOException {
        return Integer.parseInt(next());
    }

    static int[] h, nx, to, par, q;
    static int n;

    static int[] bfs(int s) {
        int[] d = new int[n + 1];
        Arrays.fill(d, -1);
        d[s] = 0;
        par[s] = 0;
        int lo = 0, hi = 0;
        q[hi++] = s;
        while (lo < hi) {
            int u = q[lo++];
            for (int e = h[u]; e != -1; e = nx[e]) {
                int v = to[e];
                if (d[v] < 0) {
                    d[v] = d[u] + 1;
                    par[v] = u;
                    q[hi++] = v;
                }
            }
        }
        return d;
    }

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        int t = ni();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            n = ni();
            int m = ni();
            h = new int[n + 1];
            nx = new int[2 * n];
            to = new int[2 * n];
            par = new int[n + 1];
            q = new int[n + 1];
            Arrays.fill(h, -1);
            int cnt = 0;
            for (int i = 0; i < n - 1; i++) {
                int a = ni(), b = ni();
                to[cnt] = b; nx[cnt] = h[a]; h[a] = cnt++;
                to[cnt] = a; nx[cnt] = h[b]; h[b] = cnt++;
            }

            int[] d1 = bfs(1);
            int[] top = new int[n + 1];
            for (int i = 0; i < n; i++) {
                int v = q[i];
                if (v == 1) continue;
                top[v] = par[v] == 1 ? v : top[par[v]];
            }

            int[] dn = bfs(n);

            int ans = d1[n];
            for (int i = 0; i < m; i++) {
                int v = ni();
                if (top[v] == top[n]) {
                    ans = Math.max(ans, dn[v] + 1);
                }
            }
            sb.append(ans).append("\n");
        }
        System.out.print(sb);
    }
}
