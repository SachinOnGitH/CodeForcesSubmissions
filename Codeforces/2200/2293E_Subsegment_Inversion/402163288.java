// Codeforces: https://codeforces.com/contest/2293/E
// Problem: Subsegment Inversion
// Submission: https://codeforces.com/contest/2293/submission/402163288
// Language: Java 21
// Submitted: 2026-12-14T15:43:41.000Z
// Rating: 2200
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        SplittableRandom rnd = new SplittableRandom(987654321L);
        long[] code = new long[m];
        for (int i = 0; i < m; i++) {
            code[i] = rnd.nextLong();
        }
        long[] all = new long[n * (m + 1)];
        long[] whole = new long[n];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            String s = sc.next();
            long zerosTotal = 0;
            for (int k = 0; k < m; k++) {
                if (s.charAt(k) == '0') {
                    zerosTotal ^= code[k];
                }
            }
            long onesSoFar = 0;
            long zerosSoFar = 0;

            for (int l = 0; l <= m; l++) {
                all[idx++] = onesSoFar ^ (zerosTotal ^ zerosSoFar);
                if (l < m) {
                    if (s.charAt(l) == '1') {
                        onesSoFar ^= code[l];
                    } else {
                        zerosSoFar ^= code[l];
                    }
                }
            }
            whole[i] = onesSoFar;
        }
        Arrays.sort(all);
        long total = 0;
        int start = 0;
        for (int i = 1; i <= all.length; i++) {
            if (i == all.length || all[i] != all[start]) {
                long g = i - start;
                total += g * (g - 1) / 2;
                start = i;
            }
        }
        Arrays.sort(whole);
        long equalPairs = 0;
        start = 0;
        for (int i = 1; i <= n; i++) {
            if (i == n || whole[i] != whole[start]) {
                long c = i - start;
                equalPairs += c * (c - 1) / 2;
                start = i;
            }
        }
        long answer = (total - (long) (m + 1) * equalPairs) / 2;
        System.out.println(answer);
    }
}
