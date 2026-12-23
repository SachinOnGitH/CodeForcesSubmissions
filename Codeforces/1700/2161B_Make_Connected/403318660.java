// Codeforces: https://codeforces.com/contest/2161/B
// Problem: Make Connected
// Submission: https://codeforces.com/contest/2161/submission/403318660
// Language: Java 21
// Submitted: 2026-12-23T05:40:06.000Z
// Rating: 1700
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            int n = sc.nextInt();
            int minRow = 1000, maxRow = -1000;
            int minCol = 1000, maxCol = -1000;
            int minDiff = 1000, maxDiff = -1000;
            int minSum = 1000, maxSum = -1000;
            int count = 0;
            for (int i = 0; i < n; i++) {
                String row = sc.next();
                for (int j = 0; j < n; j++) {
                    if (row.charAt(j) == '#') {
                        count++;
                        minRow = Math.min(minRow, i);
                        maxRow = Math.max(maxRow, i);
                        minCol = Math.min(minCol, j);
                        maxCol = Math.max(maxCol, j);
                        minDiff = Math.min(minDiff, i - j);
                        maxDiff = Math.max(maxDiff, i - j);
                        minSum = Math.min(minSum, i + j);
                        maxSum = Math.max(maxSum, i + j);
                    }
                }
            }
            if (count == 0) {
                System.out.println("YES");
            } else if (maxRow - minRow <= 1 && maxCol - minCol <= 1) {
                System.out.println("YES");
            } else if (maxDiff - minDiff <= 1) {
                System.out.println("YES");
            } else if (maxSum - minSum <= 1) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
            t--;
        }
    }
}
