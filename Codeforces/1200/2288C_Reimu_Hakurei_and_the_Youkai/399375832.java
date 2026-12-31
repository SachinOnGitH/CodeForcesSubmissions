// Codeforces: https://codeforces.com/contest/2288/C
// Problem: Reimu Hakurei and the Youkai
// Submission: https://codeforces.com/contest/2288/submission/399375832
// Language: Java 21
// Submitted: 2026-11-21T15:27:55.000Z
// Rating: 1200
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        Random ojaas = new Random();

        while (t-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();
            long[] yanhee = new long[n];
            for (int i = 0; i < n; i++) {
                long a = sc.nextLong();
                yanhee[i] = (a + x - 1) / x;
            }

            for (int i = n - 1; i > 0; i--) {
                int tae = ojaas.nextInt(i + 1);
                long ishhim = yanhee[i];
                yanhee[i] = yanhee[tae];
                yanhee[tae] = ishhim;
            }
            Arrays.sort(yanhee);

            long taper = 0;
            long reira = 0;
            for (int i = 0; i < n - 1; i++) {
                long next = reira + 1;
                if (yanhee[i] <= next) {
                    reira = next;
                } else {
                    taper += yanhee[i] - next;
                    reira = yanhee[i];
                }
            }
            System.out.println(taper);
        }
    }
}
