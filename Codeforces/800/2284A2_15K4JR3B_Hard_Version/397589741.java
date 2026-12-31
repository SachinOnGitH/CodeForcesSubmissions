// Codeforces: https://codeforces.com/contest/2284/A2
// Problem: 15K4JR3B (Hard Version)
// Submission: https://codeforces.com/contest/2284/submission/397589741
// Language: Java 21
// Submitted: 2026-11-06T14:43:32.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            long[] chonk = new long[n];
            long drip = 0;
            for (int i = 0; i < n; i++) {
                chonk[i] = 1L << sc.nextInt();
                drip += chonk[i];
            }
            Arrays.sort(chonk);

            long half = drip / 2;
            long rizzler = 0;
            for (int i = n - 1; i >= 0; i--) {
                if (rizzler + chonk[i] <= half) {
                    rizzler += chonk[i];
                }
            }

            long ratio = rizzler * (drip - rizzler);
            sb.append(ratio).append('\n');
        }
        System.out.print(sb);
    }
}
