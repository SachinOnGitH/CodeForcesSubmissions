// Codeforces: https://codeforces.com/contest/2293/C
// Problem: Suitable Pairs
// Submission: https://codeforces.com/contest/2293/submission/402139621
// Language: Java 21
// Submitted: 2026-12-14T15:00:50.000Z
// Rating: 1200
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            HashMap<Integer, Integer> last = new HashMap<>();
            HashMap<Integer, Integer> before = new HashMap<>();
            int start = 0;
            long ans = 0;
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                int p1 = last.getOrDefault(x, -2);
                int p2 = before.getOrDefault(x, -2);
                if (p1 >= start - 1) ans++;
                if (p2 >= start - 1) ans++;
                start = Math.max(start, p1 + 1);
                before.put(x, p1);
                last.put(x, i);
            }
            System.out.println(ans);
        }
    }
}
