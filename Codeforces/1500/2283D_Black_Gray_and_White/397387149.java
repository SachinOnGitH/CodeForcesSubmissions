// Codeforces: https://codeforces.com/contest/2283/D
// Problem: Black, Gray and White
// Submission: https://codeforces.com/contest/2283/submission/397387149
// Language: Java 21
// Submitted: 2026-11-04T16:17:54.000Z
// Rating: 1500
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] glizzy = new int[n + 1];
            Arrays.fill(glizzy, -1);
            int[] bussin = new int[2 * n];
            int[] yeet = new int[2 * n];
            int edges = 0;

            for (int e = 0; e < n - 1; e++) {
                int a = sc.nextInt();
                int b = sc.nextInt();
                yeet[edges] = b;
                bussin[edges] = glizzy[a];
                glizzy[a] = edges++;
                yeet[edges] = a;
                bussin[edges] = glizzy[b];
                glizzy[b] = edges++;
            }

            if (n % 2 == 0) {
                sb.append(n + 1).append('\n');
                continue;
            }

            int answer = n;
            int[] based = {n, n + 1, n + 2};

            for (int k : based) {
                int mainCharacter;
                if (k == n) mainCharacter = n;
                else if (k == n + 1) mainCharacter = (n + 1) / 2;
                else mainCharacter = 1;

                int[] npc = new int[n + 1];
                int[] vibes = new int[n];
                int head = 0, tail = 0;
                int sigmaGrind = 0;
                npc[mainCharacter] = -1;
                vibes[tail++] = mainCharacter;

                while (head < tail) {
                    int v = vibes[head++];
                    for (int e = glizzy[v]; e != -1; e = bussin[e]) {
                        int w = yeet[e];
                        if (npc[w] != 0) continue;
                        if (v == mainCharacter) npc[w] = ++sigmaGrind;
                        else npc[w] = npc[v];
                        vibes[tail++] = w;
                    }
                }

                boolean cringe = false;
                for (int i = 1; i <= n; i++) {
                    int j = k - i;
                    if (j > i && j <= n && npc[i] != npc[j]) {
                        cringe = true;
                        break;
                    }
                }

                if (cringe) {
                    answer = k;
                    break;
                }
            }
            sb.append(answer).append('\n');
        }
        System.out.print(sb);
    }
}
