// Codeforces: https://codeforces.com/contest/2278/B
// Problem: Stakes and Shapes
// Submission: https://codeforces.com/contest/2278/submission/396828913
// Language: Java 21
// Submitted: 2026-10-31T14:56:09.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            int z = sc.nextInt();

            char ch;

            if (y >= z) {
                ch = 'R';
            } else if (z >= x) {
                ch = 'S';
            } else {
                ch = 'P';
            }

            int n = x + y + z;

            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < n; i++) {
                sb.append(ch);
            }

            System.out.println(sb);
        }

        sc.close();
    }
}
