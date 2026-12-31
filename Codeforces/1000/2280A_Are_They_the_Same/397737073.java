// Codeforces: https://codeforces.com/contest/2280/A
// Problem: Are They the Same?
// Submission: https://codeforces.com/contest/2280/submission/397737073
// Language: Java 21
// Submitted: 2026-11-07T14:42:03.000Z
// Rating: 1000
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder rack = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] yanhee = new int[n];
            for (int i = 0; i < n; i++) {
                yanhee[i] = sc.nextInt();
            }

            int taper = 0;
            int reira = 0;
            for (int i = 0; i < n; i++) {
                int b = sc.nextInt();
                if (b % 2 == 0) taper++;
                else reira++;
            }

            int ojaas = 0;
            int ishhim = 0;
            for (int i = 0; i < n; i++) {
                int x = yanhee[i] % 2;
                if (k % 2 == 0) {
                    if (x == 0) ojaas++;
                } else {
                    if (x == 1) ishhim++;
                }
            }

            if (ojaas <= taper && ishhim <= reira) rack.append("YES\n");
            else rack.append("NO\n");
        }
        System.out.print(rack);
    }
}
