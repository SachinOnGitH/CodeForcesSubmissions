// Codeforces: https://codeforces.com/contest/2305/D
// Problem: Separate Lily Pads
// Submission: https://codeforces.com/contest/2305/submission/403464346
// Language: Java 21
// Submitted: 2026-12-24T14:58:49.000Z
// Rating: 1300
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            TreeMap<Integer, Long> map = new TreeMap<>();
            while (n-- > 0) map.merge(s.nextInt(), 1L, Long::sum);
            long res = 0;
            while (!map.isEmpty()) {
                Map.Entry<Integer, Long> e = map.pollFirstEntry();
                int x = e.getKey();
                long c = e.getValue() - 1;
                if (x == 1 << 30) res += c * (c + 1) / 2;
                else if (c > 0) {
                    res += c;
                    map.merge(x + (x & -x), c, Long::sum);
                }
            }
            System.out.println(res);
        }
    }
}
