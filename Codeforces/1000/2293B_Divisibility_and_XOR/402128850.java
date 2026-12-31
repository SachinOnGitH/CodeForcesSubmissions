// Codeforces: https://codeforces.com/contest/2293/B
// Problem: Divisibility and XOR
// Submission: https://codeforces.com/contest/2293/submission/402128850
// Language: Java 21
// Submitted: 2026-12-14T14:45:36.000Z
// Rating: 1000
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            if (k > n + 1) {
                System.out.println("NO");
                continue;
            }

            System.out.println("YES");

            if (k <= 2) {
                System.out.println(2);
                System.out.println("1 " + ((1L << n) + 1));
                continue;
            }

            int m = k;
            if ((n - m) % 2 == 0) {
                m++;
            }

            System.out.println(m);
            System.out.print("1 ");

            long value = 3;
            for (int i = 0; i < m - 2; i++) {
                System.out.print(value + " ");
                value *= 2;
            }

            System.out.println((1L << n) + (1L << (m - 2)));
        }
        sc.close();
    }
}
