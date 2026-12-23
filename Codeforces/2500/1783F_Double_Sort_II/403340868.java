// Codeforces: https://codeforces.com/contest/1783/F
// Problem: Double Sort II
// Submission: https://codeforces.com/contest/1783/submission/403340868
// Language: Java 21
// Submitted: 2026-12-23T10:36:07.000Z
// Rating: 2500
import java.util.Scanner;
public class Main {
    static int[] a;
    static int[] b;
    static int[] idA;
    static int[] idB;
    static int[] start;
    static int[] match;
    static boolean[] visited;
    static boolean find(int u) {
        visited[u] = true;
        int i = start[u];
        do {
            int v = idB[i];
            if (match[v] == 0 || (!visited[idA[match[v]]] && find(idA[match[v]]))) {
                match[v] = i;
                return true;
            }
            i = a[i];
        } while (i != start[u]);
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        a = new int[n + 1];
        b = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 1; i <= n; i++) {
            b[i] = sc.nextInt();
        }
        idA = new int[n + 1];
        idB = new int[n + 1];
        start = new int[n + 1];
        match = new int[n + 1];
        int countA = 0;
        int countB = 0;
        for (int i = 1; i <= n; i++) {
            if (idA[i] == 0) {
                countA++;
                start[countA] = i;
                for (int j = i; idA[j] == 0; j = a[j]) {
                    idA[j] = countA;
                }
            }
            if (idB[i] == 0) {
                countB++;
                for (int j = i; idB[j] == 0; j = b[j]) {
                    idB[j] = countB;
                }
            }
        }
        int matched = 0;
        for (int u = 1; u <= countA; u++) {
            visited = new boolean[n + 1];
            if (find(u)) {
                matched++;
            }
        }
        boolean[] skip = new boolean[n + 1];
        for (int v = 1; v <= countB; v++) {
            skip[match[v]] = true;
        }
        System.out.println(n - matched);
        for (int i = 1; i <= n; i++) {
            if (!skip[i]) {
                System.out.print(i + " ");
            }
        }
    }
}
