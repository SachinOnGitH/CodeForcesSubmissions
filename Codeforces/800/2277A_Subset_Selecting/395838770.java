// Codeforces: https://codeforces.com/contest/2277/A
// Problem: Subset Selecting
// Submission: https://codeforces.com/contest/2277/submission/395838770
// Language: Java 21
// Submitted: 2026-10-24T11:28:49.000Z
// Rating: 800

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int[] freq = new int[n + 1];

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                freq[x]++;
            }

            int prefix = 0;
            int ans = 0;

            for (int x = 0; x <= n; x++) {
                prefix += freq[x];

                if (freq[x] == 0 || prefix < k * (x + 1)) {
                    break;
                }

                ans++;
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
