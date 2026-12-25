// Codeforces: https://codeforces.com/contest/1487/F
// Problem: Ones
// Submission: https://codeforces.com/contest/1487/submission/403604868
// Language: Java 21
// Submitted: 2026-12-25T14:17:40.000Z
// Rating: 2900
import java.util.*;
import java.math.BigInteger;
public class Main {
    static BigInteger[] one = new BigInteger[52];
    static List<Map<BigInteger, Long>> memo = new ArrayList<>();
    static long solve(BigInteger n, int k) {
        if (n.signum() == 0) return 0;
        if (k == 1) return n.longValue();
        if (memo.get(k).containsKey(n)) return memo.get(k).get(n);
        BigInteger[] d = n.divideAndRemainder(one[k]);
        long q = d[0].longValue();
        long res = q * k + solve(d[1], k - 1);
        if (d[1].signum() > 0) res = Math.min(res, (q + 1) * k + solve(one[k].subtract(d[1]), k - 1));
        memo.get(k).put(n, res);
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BigInteger n = sc.nextBigInteger();
        one[0] = BigInteger.ZERO;
        memo.add(new HashMap<>());
        for (int i = 1; i < 52; i++) {
            one[i] = one[i - 1].multiply(BigInteger.TEN).add(BigInteger.ONE);
            memo.add(new HashMap<>());
        }
        System.out.println(solve(n, 51));
    }
}
