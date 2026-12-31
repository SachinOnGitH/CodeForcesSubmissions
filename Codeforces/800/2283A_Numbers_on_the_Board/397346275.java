// Codeforces: https://codeforces.com/contest/2283/A
// Problem: Numbers on the Board
// Submission: https://codeforces.com/contest/2283/submission/397346275
// Language: Java 21
// Submitted: 2026-11-04T14:47:47.000Z
// Rating: 800

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();

            int n = r - l + 1;
            int ans;

            if (l > 0 || r < 0) {
                ans = n - 1;
            } else if (l == -r) {
                ans = 0;
            } else {
                int m = Math.min(-l, r);
                ans = n - (2 * m + 2);
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
