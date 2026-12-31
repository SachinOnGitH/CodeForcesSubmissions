// Codeforces: https://codeforces.com/contest/2295/D
// Problem: Big Jumps
// Submission: https://codeforces.com/contest/2295/submission/401722518
// Language: Java 21
// Submitted: 2026-12-11T15:12:35.000Z
// Rating: 1100
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            long ans = 0;
            long rowSize = 1;
            long colSize = 1;
            char rowDir = ' ';
            char colDir = ' ';

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);

                if (c == 'L' || c == 'R') {
                    if (rowDir != ' ' && rowDir != c) {
                        ans += rowSize - 1;
                    }
                    rowSize++;
                    rowDir = c;
                    colSize = 1;
                    colDir = ' ';
                } else {
                    if (colDir != ' ' && colDir != c) {
                        ans += colSize - 1;
                    }
                    colSize++;
                    colDir = c;
                    rowSize = 1;
                    rowDir = ' ';
                }
            }

            System.out.println(ans);
        }
    }
}
