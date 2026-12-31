// Codeforces: https://codeforces.com/contest/2289/A
// Problem: Problem from Dolgoderevenskoye
// Submission: https://codeforces.com/contest/2289/submission/399447449
// Language: Java 21
// Submitted: 2026-11-22T09:08:05.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long yanhee = sc.nextLong();

            if (yanhee % 4 == 2) {
                System.out.println("No");
            } else {
                System.out.println("Yes");
            }
        }
    }
}
