// Codeforces: https://codeforces.com/contest/2296/E
// Problem: Enchanted Typewriter
// Submission: https://codeforces.com/contest/2296/submission/401963079
// Language: Java 21
// Submitted: 2026-12-13T08:39:45.000Z
// Rating: 1300
import java.util.Scanner;

public class Main {
    static boolean isVowel(char c) {
        return c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            char[] s = sc.next().toCharArray();
            int n = s.length;
            char[] ans = new char[n];

            int left = 0;
            int right = n - 1;
            boolean reversed = false;
            boolean possible = true;

            // undo the key presses, from last to first
            for (int i = n - 1; i >= 0; i--) {
                char front = reversed ? s[right] : s[left];
                char back = reversed ? s[left] : s[right];

                if (!isVowel(back)) {
                    // last key was this consonant, remove it from the end
                    ans[i] = back;
                    if (reversed) {
                        left++;
                    } else {
                        right--;
                    }
                } else if (isVowel(front)) {
                    // last key was this vowel, remove it and reverse back
                    ans[i] = front;
                    if (reversed) {
                        right--;
                    } else {
                        left++;
                    }
                    reversed = !reversed;
                } else {
                    possible = false;
                    break;
                }
            }

            if (possible) {
                System.out.println(new String(ans));
            } else {
                System.out.println(-1);
            }
        }

        sc.close();
    }
}
