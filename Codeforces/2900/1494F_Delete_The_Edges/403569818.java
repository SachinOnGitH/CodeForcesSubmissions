// Codeforces: https://codeforces.com/contest/1494/F
// Problem: Delete The Edges
// Submission: https://codeforces.com/contest/1494/submission/403569818
// Language: Java 21
// Submitted: 2026-12-25T07:03:18.000Z
// Rating: 2900
import java.util.*;
public class Main {
    static int[] par;
    static int find(int x) {
        while (par[x] != x) x = par[x] = par[par[x]];
        return x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] x = new int[m], y = new int[m];
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i <= n; i++) g.add(new ArrayList<>());
        for (int i = 0; i < m; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
            g.get(x[i]).add(i);
            g.get(y[i]).add(i);
        }
        par = new int[n + 1];
        for (int v = 1; v <= n; v++) {
            for (int w = -1; w < g.get(v).size(); w++) {
                boolean[] used = new boolean[m];
                List<Integer> star = new ArrayList<>();
                for (int j = 0; j < g.get(v).size(); j++) {
                    int e = g.get(v).get(j), u = x[e] + y[e] - v;
                    if ((g.get(u).size() % 2 == 1) != (j == w)) {
                        used[e] = true;
                        star.add(u);
                    }
                }
                int[] d = new int[n + 1];
                for (int i = 1; i <= n; i++) par[i] = i;
                for (int e = 0; e < m; e++) {
                    if (used[e]) continue;
                    d[x[e]]++;
                    d[y[e]]++;
                    par[find(x[e])] = find(y[e]);
                }
                int odd = 0;
                boolean ok = true;
                for (int i = 1; i <= n; i++) {
                    odd += d[i] % 2;
                    if (d[i] > 0 && (d[v] == 0 || find(i) != find(v))) ok = false;
                }
                if (!ok || odd > 2 || (odd == 2 && d[v] % 2 == 0)) continue;
                List<Integer> path = new ArrayList<>();
                int[] stack = new int[m + 1], ptr = new int[n + 1];
                int top = 0;
                stack[0] = v;
                while (top >= 0) {
                    int a = stack[top];
                    while (ptr[a] < g.get(a).size() && used[g.get(a).get(ptr[a])]) ptr[a]++;
                    if (ptr[a] == g.get(a).size()) {
                        path.add(a);
                        top--;
                    } else {
                        int e = g.get(a).get(ptr[a]);
                        used[e] = true;
                        stack[++top] = x[e] + y[e] - a;
                    }
                }
                if (!star.isEmpty()) {
                    path.add(-1);
                    for (int u : star) {
                        path.add(u);
                        path.add(v);
                    }
                }
                System.out.println(path.size());
                for (int a : path) System.out.print(a + " ");
                return;
            }
        }
        System.out.println(0);
    }
}
