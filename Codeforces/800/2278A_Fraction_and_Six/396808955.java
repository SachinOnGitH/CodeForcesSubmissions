// Codeforces: https://codeforces.com/contest/2278/A
// Problem: Fraction and Six
// Submission: https://codeforces.com/contest/2278/submission/396808955
// Language: Java 21
// Submitted: 2026-10-31T14:38:50.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            String p = sc.next();
            String q = sc.next();

            int[] freq = new int[26];

            for (char c : p.toCharArray()) {
                freq[c - 'a']++;
            }

            for (char c : q.toCharArray()) {
                freq[c - 'a']--;
            }

            boolean possible = true;
            String target = "six";

            for (char c : target.toCharArray()) {
                freq[c - 'a']--;
            }

            for (int count : freq) {
                if (count != 0) {
                    possible = false;
                    break;
                }
            }

            System.out.println(possible ? "YES" : "NO");
        }

        sc.close();
    }
}
