// Codeforces: https://codeforces.com/contest/2081/B
// Problem: Balancing
// Submission: https://codeforces.com/contest/2081/submission/402244081
// Language: Java 21
// Submitted: 2026-12-15T07:44:39.000Z
// Rating: 2500
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            int cnt = 0;
            int first = -1;
            int last = -1;

            for (int i = 0; i < n - 1; i++) {
                if (a[i] > a[i + 1]) {
                    cnt++;
                    if (first == -1) first = i;
                    last = i;
                }
            }

            int ans;
            if (cnt % 2 == 1) {
                ans = (cnt + 1) / 2;
            } else if (cnt == 0) {
                ans = 0;
            } else if (a[last + 1] - a[first] >= last + 1 - first) {
                ans = cnt / 2;
            } else {
                ans = cnt / 2 + 1;
            }

            System.out.println(ans);
        }
    }
}
