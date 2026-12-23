// Codeforces: https://codeforces.com/contest/2144/E2
// Problem: Looking at Towers (difficult version)
// Submission: https://codeforces.com/contest/2144/submission/403351959
// Language: Java 21
// Submitted: 2026-12-23T12:40:01.000Z
// Rating: 2500
import java.util.Scanner;
import java.util.Arrays;
public class Main {
    static long mod = 998244353;
    static long[] power;
    static long[] inverse;
    static int[] tree;
    static int get(int j) {
        int result = 0;
        while (j > 0) {
            result = result + tree[j];
            j = j - (j & -j);
        }
        return result;
    }
    static long[] solve(int[] a) {
        int n = a.length;
        int[] seen = new int[n];
        int k = 0;
        for (int i = 0; i < n; i++) {
            if (k == 0 || a[i] > seen[k - 1]) {
                seen[k] = a[i];
                k++;
            }
        }
        long[] dp = new long[k];
        tree = new int[k];
        dp[0] = 1;
        long[] before = new long[n];
        for (int i = 0; i < n; i++) {
            before[i] = dp[k - 1] * power[get(k - 1)] % mod;
            int index = Arrays.binarySearch(seen, 0, k, a[i]);
            boolean found = index >= 0;
            if (!found) {
                index = -index - 1;
            }
            for (int j = index + 1; j < k; j = j + (j & -j)) {
                tree[j]++;
            }
            if (found && index < k - 1) {
                long value = dp[index] * power[get(index)] % mod;
                dp[index + 1] = (dp[index + 1] + value * inverse[get(index + 1)]) % mod;
            }
        }
        return before;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        power = new long[300001];
        inverse = new long[300001];
        power[0] = 1;
        inverse[0] = 1;
        for (int i = 1; i <= 300000; i++) {
            power[i] = power[i - 1] * 2 % mod;
            inverse[i] = inverse[i - 1] * ((mod + 1) / 2) % mod;
        }
        int t = sc.nextInt();
        while (t > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] reversed = new int[n];
            int max = 0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                max = Math.max(max, a[i]);
            }
            for (int i = 0; i < n; i++) {
                reversed[i] = a[n - 1 - i];
            }
            long[] left = solve(a);
            long[] right = solve(reversed);
            long answer = 0;
            long later = 0;
            for (int i = n - 1; i >= 0; i--) {
                long current = 0;
                if (a[i] == max) {
                    current = right[n - 1 - i];
                    answer = (answer + left[i] * (current + later)) % mod;
                }
                later = (later * 2 + current) % mod;
            }
            System.out.println(answer);
            t--;
        }
    }
}
