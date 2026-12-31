// Codeforces: https://codeforces.com/contest/2292/B
// Problem: Grapefruit Juice
// Submission: https://codeforces.com/contest/2292/submission/400012287
// Language: Java 21
// Submitted: 2026-11-27T14:40:45.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            long p = sc.nextLong();
            long[] taste = new long[n];
            for (int i = 0; i < n; i++) {
                taste[i] = sc.nextLong();
            }

            Arrays.sort(taste);

            long[] prefix = new long[n + 1];
            for (int i = 0; i < n; i++) {
                prefix[i + 1] = prefix[i] + taste[i];
            }

            long best = 0;
            for (int glasses = 0; (long) glasses * k <= n; glasses++) {
                int used = glasses * k;
                long total = glasses * p + prefix[n] - prefix[used];
                best = Math.max(best, total);
            }
            System.out.println(best);
        }
    }
}
