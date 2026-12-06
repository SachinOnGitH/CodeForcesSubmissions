// Codeforces: https://codeforces.com/contest/2190/B2
// Problem: Sub-RBS (Hard Version)
// Submission: https://codeforces.com/contest/2190/submission/401056943
// Language: Java 21
// Submitted: 2026-12-06T06:09:00.000Z
// Rating: 1900
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static final long MOD = 998244353L;
    static String s;
    static int n;
    static HashMap<Long, Long> cntMemo = new HashMap<>();
    static HashMap<Long, Long> lenMemo = new HashMap<>();

    static long key(int idx, int p, int b, int c) {
        return (((long) idx * 3 + p) * 128 + b) * 3 + c;
    }

    static long cnt(int idx, int p, int b, int c) {
        if (idx == n) {
            return (p == 2 && b == 0 && c == 2) ? 1 : 0;
        }
        long k = key(idx, p, b, c);
        Long cached = cntMemo.get(k);
        if (cached != null) return cached;

        long res = cnt(idx + 1, p, b, c);
        char ch = s.charAt(idx);

        if (p == 0) {
            if (ch == '(') res += cnt(idx + 1, 0, b + 1, 0);
            else if (b >= 1) res += cnt(idx + 1, 1, b - 1, 0);
        } else if (p == 1) {
            if (ch == ')') {
                if (b >= 1) res += cnt(idx + 1, 1, b - 1, 0);
            } else {
                res += cnt(idx + 1, 2, b + 1, 1);
            }
        } else {
            if (ch == '(') res += cnt(idx + 1, 2, b + 1, Math.min(2, c + 1));
            else if (b >= 1) res += cnt(idx + 1, 2, b - 1, c);
        }

        res %= MOD;
        cntMemo.put(k, res);
        return res;
    }

    static long len(int idx, int p, int b, int c) {
        if (idx == n) return 0;
        long k = key(idx, p, b, c);
        Long cached = lenMemo.get(k);
        if (cached != null) return cached;

        long res = len(idx + 1, p, b, c);
        char ch = s.charAt(idx);

        if (p == 0) {
            if (ch == '(') {
                res += len(idx + 1, 0, b + 1, 0) + cnt(idx + 1, 0, b + 1, 0);
            } else if (b >= 1) {
                res += len(idx + 1, 1, b - 1, 0) + cnt(idx + 1, 1, b - 1, 0);
            }
        } else if (p == 1) {
            if (ch == ')') {
                if (b >= 1) {
                    res += len(idx + 1, 1, b - 1, 0) + cnt(idx + 1, 1, b - 1, 0);
                }
            } else {
                res += len(idx + 1, 2, b + 1, 1) + cnt(idx + 1, 2, b + 1, 1);
            }
        } else {
            if (ch == '(') {
                int c2 = Math.min(2, c + 1);
                res += len(idx + 1, 2, b + 1, c2) + cnt(idx + 1, 2, b + 1, c2);
            } else if (b >= 1) {
                res += len(idx + 1, 2, b - 1, c) + cnt(idx + 1, 2, b - 1, c);
            }
        }

        res %= MOD;
        lenMemo.put(k, res);
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            n = sc.nextInt();
            s = sc.next();
            cntMemo.clear();
            lenMemo.clear();
            long ans = (len(0, 0, 0, 0) - 2 * cnt(0, 0, 0, 0)) % MOD;
            if (ans < 0) ans += MOD;
            System.out.println(ans);
        }
    }
}
