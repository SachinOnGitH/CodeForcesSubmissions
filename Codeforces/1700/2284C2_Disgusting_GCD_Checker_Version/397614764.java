// Codeforces: https://codeforces.com/contest/2284/C2
// Problem: Disgusting + GCD (Checker Version)
// Submission: https://codeforces.com/contest/2284/submission/397614764
// Language: Java 21
// Submitted: 2026-11-06T15:29:08.000Z
// Rating: 1700
import java.util.*;

public class Main {
    static int gcd(int x, int y) {
        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder rack = new StringBuilder();

        while (t-- > 0) {
            int yanhee = sc.nextInt();
            int taper = sc.nextInt();

            if (yanhee == taper) {
                rack.append("0\n");
                continue;
            }
            if (gcd(yanhee, taper) == 1) {
                rack.append("1\n").append(taper - yanhee).append('\n');
                continue;
            }

            boolean found = false;
            int limit = Math.min(taper - 1, yanhee + 400);
            for (int reira = yanhee + 1; reira <= limit; reira++) {
                if (gcd(reira, yanhee) == 1 && gcd(reira, taper) == 1) {
                    rack.append("2\n");
                    rack.append(reira - yanhee).append(' ').append(taper - reira).append('\n');
                    found = true;
                    break;
                }
            }
            if (found) continue;

            int tae = taper - yanhee + 1;
            int[] ojaas = new int[tae];
            int[] ishhim = new int[tae];
            Arrays.fill(ojaas, 1000);
            ojaas[0] = 0;

            for (int j = 1; j < tae; j++) {
                for (int i = 0; i < j; i++) {
                    if (ojaas[i] + 1 < ojaas[j] && gcd(yanhee + i, yanhee + j) == 1) {
                        ojaas[j] = ojaas[i] + 1;
                        ishhim[j] = i;
                    }
                }
            }

            int steps = ojaas[tae - 1];
            int[] xs = new int[steps];
            int cur = tae - 1;
            for (int s = steps - 1; s >= 0; s--) {
                xs[s] = cur - ishhim[cur];
                cur = ishhim[cur];
            }

            rack.append(steps).append('\n');
            for (int s = 0; s < steps; s++) {
                rack.append(xs[s]).append(s == steps - 1 ? '\n' : ' ');
            }
        }
        System.out.print(rack);
    }
}
