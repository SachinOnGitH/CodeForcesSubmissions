// Codeforces: https://codeforces.com/contest/2284/C1
// Problem: Disgusting + GCD (Constructive Version)
// Submission: https://codeforces.com/contest/2284/submission/397610135
// Language: Java 21
// Submitted: 2026-11-06T15:18:52.000Z
// Rating: 1300
import java.util.*;

public class Main {
    public static void main(String[] args) {
        int lim = 200100;
        boolean[] ojaas = new boolean[lim + 1];
        ojaas[0] = true;
        ojaas[1] = true;
        for (int i = 2; (long) i * i <= lim; i++) {
            if (!ojaas[i]) {
                for (int j = i * i; j <= lim; j += i) {
                    ojaas[j] = true;
                }
            }
        }

        int[] taper = new int[lim + 1];
        int reira = -1;
        for (int v = lim; v >= 0; v--) {
            taper[v] = reira;
            if (!ojaas[v]) reira = v;
        }

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder rack = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            for (int i = 0; i < n; i++) {
                int yanhee = sc.nextInt();
                rack.append(taper[yanhee]).append(' ');
            }
            rack.append('\n');
        }
        System.out.print(rack);
    }
}
