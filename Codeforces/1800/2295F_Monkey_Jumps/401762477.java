// Codeforces: https://codeforces.com/contest/2295/F
// Problem: Monkey Jumps
// Submission: https://codeforces.com/contest/2295/submission/401762477
// Language: Java 21
// Submitted: 2026-12-11T16:06:16.000Z
// Rating: 1800
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int s = sc.nextInt();

            long[] h = new long[n + 1];
            for (int i = 1; i <= n; i++) {
                h[i] = sc.nextLong();
            }

            int[] eu = new int[m];
            int[] ev = new int[m];
            int[] start = new int[n + 2];

            for (int i = 0; i < m; i++) {
                eu[i] = sc.nextInt();
                ev[i] = sc.nextInt();
                start[eu[i] + 1]++;
                start[ev[i] + 1]++;
            }

            for (int i = 1; i <= n + 1; i++) {
                start[i] += start[i - 1];
            }

            long[] adj = new long[2 * m];
            int[] fill = new int[n + 2];
            for (int i = 0; i < m; i++) {
                int u = eu[i];
                int v = ev[i];
                adj[start[u] + fill[u]++] = (h[v] << 18) | v;
                adj[start[v] + fill[v]++] = (h[u] << 18) | u;
            }

            int[] ptr = new int[n + 2];
            for (int i = 1; i <= n; i++) {
                Arrays.sort(adj, start[i], start[i + 1]);
                ptr[i] = start[i];
            }

            int mask = (1 << 18) - 1;
            int[] dist = new int[n + 1];
            Arrays.fill(dist, -1);
            int[] queue = new int[n];
            int head = 0;
            int tail = 0;

            dist[s] = 0;
            queue[tail++] = s;

            while (head < tail) {
                int u = queue[head++];

                for (int j = start[u]; j < start[u + 1]; j++) {
                    int v = (int) (adj[j] & mask);
                    if (h[v] > h[u]) {
                        continue;
                    }

                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        queue[tail++] = v;
                    }

                    long limit = 2 * h[u] - h[v];
                    while (ptr[v] < start[v + 1]) {
                        int k = (int) (adj[ptr[v]] & mask);
                        if (dist[k] != -1) {
                            ptr[v]++;
                        } else if (h[k] <= limit) {
                            dist[k] = dist[u] + 1;
                            queue[tail++] = k;
                            ptr[v]++;
                        } else {
                            break;
                        }
                    }
                }
            }

            for (int i = 1; i <= n; i++) {
                System.out.print(dist[i] + " ");
            }
            System.out.println();
        }
    }
}
