// Codeforces: https://codeforces.com/contest/2305/E
// Problem: No Trace
// Submission: https://codeforces.com/contest/2305/submission/403469184
// Language: Java 21
// Submitted: 2026-12-24T15:04:20.000Z
// Rating: 1400
import java.util.Scanner;
import java.util.TreeMap;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            TreeMap<Long, Integer>[] map = new TreeMap[]{new TreeMap<>(), new TreeMap<>()};
            map[0].put(0L, 1);
            long v = 0, res = 0;
            int p = 0;
            while (n-- > 0) {
                if (s.next().equals("T")) v += s.nextLong();
                else {
                    v = -v;
                    p ^= 1;
                }
                int c = map[p].getOrDefault(v, 0);
                res += c;
                map[p].put(v, c + 1);
            }
            System.out.println(res);
        }
    }
}
