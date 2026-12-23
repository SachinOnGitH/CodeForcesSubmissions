// Codeforces: https://codeforces.com/contest/2052/F
// Problem: Fix Flooded Floor
// Submission: https://codeforces.com/contest/2052/submission/403343502
// Language: Java 21
// Submitted: 2026-12-23T11:06:21.000Z
// Rating: 1700
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            int n = sc.nextInt();
            String first = sc.next();
            String second = sc.next();
            boolean topUsed = false;
            boolean bottomUsed = false;
            boolean possible = true;
            boolean multiple = false;
            for (int i = 0; i < n; i++) {
                boolean top = first.charAt(i) == '.' && !topUsed;
                boolean bottom = second.charAt(i) == '.' && !bottomUsed;
                topUsed = false;
                bottomUsed = false;
                if (top && bottom) {
                    if (i + 1 < n && first.charAt(i + 1) == '.' && second.charAt(i + 1) == '.') {
                        multiple = true;
                    }
                } else if (top) {
                    if (i + 1 < n && first.charAt(i + 1) == '.') {
                        topUsed = true;
                    } else {
                        possible = false;
                    }
                } else if (bottom) {
                    if (i + 1 < n && second.charAt(i + 1) == '.') {
                        bottomUsed = true;
                    } else {
                        possible = false;
                    }
                }
            }
            if (!possible) {
                System.out.println("None");
            } else if (multiple) {
                System.out.println("Multiple");
            } else {
                System.out.println("Unique");
            }
            t--;
        }
    }
}
