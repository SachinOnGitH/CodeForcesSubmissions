// Codeforces: https://codeforces.com/contest/2297/C
// Problem: MEX and XOR
// Submission: https://codeforces.com/contest/2297/submission/402312102
// Language: Java 21
// Submitted: 2026-12-15T14:49:32.000Z
// Rating: 1200
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            if (n % 4 == 3) {
                System.out.println(0);
            } else if (n % 4 == 0 || n == 1) {
                System.out.println(1);
            } else {
                System.out.println(2);
            }
        }
    }
}
