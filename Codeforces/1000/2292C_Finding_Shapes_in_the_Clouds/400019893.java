// Codeforces: https://codeforces.com/contest/2292/C
// Problem: Finding Shapes in the Clouds
// Submission: https://codeforces.com/contest/2292/submission/400019893
// Language: Java 21
// Submitted: 2026-11-27T14:51:15.000Z
// Rating: 1000
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            if (n % 2 != 0) {
                System.out.println("NO");
                continue;
            }

            boolean found = false;
            for (int i = 0; i < n - 1; i++) {
                if (s.charAt(i) == s.charAt(i + 1)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
