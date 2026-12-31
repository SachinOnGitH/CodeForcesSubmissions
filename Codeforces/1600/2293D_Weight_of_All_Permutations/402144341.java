// Codeforces: https://codeforces.com/contest/2293/D
// Problem: Weight of All Permutations
// Submission: https://codeforces.com/contest/2293/submission/402144341
// Language: Java 21
// Submitted: 2026-12-14T15:08:06.000Z
// Rating: 1600
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        long mod = 998244353;
        while (t-- > 0) {
            int n = sc.nextInt();
            HashMap<Integer, Integer> freq = new HashMap<>();
            long diff = 0;
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                int same = freq.getOrDefault(x, 0);

                diff += 2L * (i - same);
                freq.put(x, same + 1);
            }
            long fact = 1;
            for (int i = 2; i < n; i++) {
                fact = fact * i % mod;
            }
            long ans = fact * ((n + diff) % mod) % mod;
            System.out.println(ans);
        }
    }
}
