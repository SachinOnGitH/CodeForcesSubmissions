// Codeforces: https://codeforces.com/contest/2273/B
// Problem: Robot Championship
// Submission: https://codeforces.com/contest/2273/submission/400326608
// Language: Java 21
// Submitted: 2026-11-29T14:09:51.000Z
// Rating: 1900
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int count = 0;
            for (int a = 0; a < 3; a++) {
                int want = (a + count) % 3;
                int v = 2 * n;
                while (v % 3 != want) {
                    v--;
                }
                while (v >= 2) {
                    count++;
                    v -= 2;
                }
            }
            System.out.println(count);
            int done = 0;
            for (int a = 0; a < 3; a++) {
                int want = (a + done) % 3;
                int v = 2 * n;
                while (v % 3 != want) {
                    v--;
                }
                while (v >= 2) {
                    System.out.print(v + " ");
                    done++;
                    v -= 2;
                }
            }
            System.out.println();
        }
    }
}
