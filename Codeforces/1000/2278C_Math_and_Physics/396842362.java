// Codeforces: https://codeforces.com/contest/2278/C
// Problem: Math and Physics
// Submission: https://codeforces.com/contest/2278/submission/396842362
// Language: Java 21
// Submitted: 2026-10-31T15:07:46.000Z
// Rating: 1000
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            long sum = 0;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                sum += a[i];
            }

            boolean possible = false;

            for (int i = 1; i < n - 1; i++) {
                if (a[i] >= 2) {
                    possible = true;
                    break;
                }
            }

            if (possible) {
                System.out.println(sum - 1);
            } else if (a[0] >= 2 || a[n - 1] >= 2) {
                System.out.println(sum - (n - 1));
            } else {
                System.out.println(-1);
            }
        }

        sc.close();
    }
}
