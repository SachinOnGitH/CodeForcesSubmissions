// Codeforces: https://codeforces.com/contest/2284/B
// Problem: Introduction to the Niche Internet
// Submission: https://codeforces.com/contest/2284/submission/397600293
// Language: Java 21
// Submitted: 2026-11-06T14:59:47.000Z
// Rating: 1100
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder rack = new StringBuilder();
        Random ojaas = new Random();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] yanhee = new int[n];
            for (int i = 0; i < n; i++) {
                yanhee[i] = sc.nextInt();
            }

            for (int i = n - 1; i > 0; i--) {
                int tae = ojaas.nextInt(i + 1);
                int ishhim = yanhee[i];
                yanhee[i] = yanhee[tae];
                yanhee[tae] = ishhim;
            }
            Arrays.sort(yanhee);

            int taper = 0;
            for (int i = n - 1; i >= 0 && yanhee[i] == yanhee[n - 1]; i--) {
                taper++;
            }

            if (k < taper) {
                rack.append("NO\n");
                continue;
            }

            rack.append("YES\n");
            int reira = n - k;
            for (int i = reira; i < n; i++) {
                rack.append(yanhee[i]).append(' ');
            }
            for (int i = reira - 1; i >= 0; i--) {
                rack.append(yanhee[i]).append(' ');
            }
            rack.append('\n');
        }
        System.out.print(rack);
    }
}
