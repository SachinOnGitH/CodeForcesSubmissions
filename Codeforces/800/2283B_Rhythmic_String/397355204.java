// Codeforces: https://codeforces.com/contest/2283/B
// Problem: Rhythmic String
// Submission: https://codeforces.com/contest/2283/submission/397355204
// Language: Java 21
// Submitted: 2026-11-04T15:01:47.000Z
// Rating: 800

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int maxCount = 0;

            for (int i = 0; i < n; i++) {
                int count = 0;

                for (int j = 0; j < n; j++) {
                    if (a[j] % a[i] == 0) {
                        count++;
                    }
                }

                maxCount = Math.max(maxCount, count);
            }

            System.out.println(n - maxCount);
        }

        sc.close();
    }
}
