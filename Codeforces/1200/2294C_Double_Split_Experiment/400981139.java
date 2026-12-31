// Codeforces: https://codeforces.com/contest/2294/C
// Problem: Double Split Experiment
// Submission: https://codeforces.com/contest/2294/submission/400981139
// Language: Java 21
// Submitted: 2026-12-05T15:04:32.000Z
// Rating: 1200
import java.util.HashMap;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] p = new long[n + 1];
            for (int i = 1; i <= n; i++) {
                p[i] = p[i - 1] + sc.nextInt();
            }
            long total = p[n];
            HashMap<Long, Integer> seen = new HashMap<>();
            long ans = 0;
            for (int i = n - 2; i >= 1; i--) {
                seen.merge(p[i + 1], 1, Integer::sum);

                long x = p[i];
                if (x == -1) {
                    if (total == -1) {
                        ans += n - 1 - i;
                    }
                } else {
                    long num = x * (total + 1);
                    if (num % (x + 1) == 0) {
                        long y = num / (x + 1);
                        ans += seen.getOrDefault(y, 0);
                    }
                }
            }
            System.out.println(ans);
        }
    }
}
