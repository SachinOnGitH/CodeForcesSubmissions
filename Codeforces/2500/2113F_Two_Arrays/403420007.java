// Codeforces: https://codeforces.com/contest/2113/F
// Problem: Two Arrays
// Submission: https://codeforces.com/contest/2113/submission/403420007
// Language: Java 21
// Submitted: 2026-12-24T07:44:55.000Z
// Rating: 2500
import java.util.*;
import java.io.*;
public class Main {
    static int[] head, nxt, to, id, deg;
    static int cnt;
    static void add(int u, int v, int e) {
        to[cnt] = v;
        id[cnt] = e;
        nxt[cnt] = head[u];
        head[u] = cnt++;
        deg[u]++;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }
            head = new int[2 * n + 1];
            deg = new int[2 * n + 1];
            nxt = new int[8 * n];
            to = new int[8 * n];
            id = new int[8 * n];
            cnt = 0;
            Arrays.fill(head, -1);
            for (int i = 0; i < n; i++) {
                add(a[i], b[i], i);
                add(b[i], a[i], i);
            }
            int m = n;
            for (int v = 1; v <= 2 * n; v++) {
                if (deg[v] % 2 == 1) {
                    add(0, v, m);
                    add(v, 0, m);
                    m++;
                }
            }
            boolean[] used = new boolean[m];
            for (int v = 0; v <= 2 * n; v++) {
                int u = v;
                while (head[u] != -1) {
                    int k = head[u];
                    head[u] = nxt[k];
                    int e = id[k];
                    if (used[e]) {
                        continue;
                    }
                    used[e] = true;
                    if (e < n) {
                        a[e] = u;
                        b[e] = to[k];
                    }
                    u = to[k];
                }
            }
            HashSet<Integer> x = new HashSet<>();
            HashSet<Integer> y = new HashSet<>();
            for (int i = 0; i < n; i++) {
                x.add(a[i]);
                y.add(b[i]);
            }
            out.println(x.size() + y.size());
            for (int i = 0; i < n; i++) {
                out.print(a[i] + " ");
            }
            out.println();
            for (int i = 0; i < n; i++) {
                out.print(b[i] + " ");
            }
            out.println();
        }
        out.close();
    }
}
