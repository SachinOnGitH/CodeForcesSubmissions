// Codeforces: https://codeforces.com/contest/2272/B
// Problem: Frogs Jump
// Submission: https://codeforces.com/contest/2272/submission/396125317
// Language: Java 21
// Submitted: 2026-10-26T14:52:36.000Z
// Rating: 1000
import java.io.*;

public class Main {

    static int pairs(String s) {
        int total = 0;
        int run = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'f') {
                run++;
            } else {
                total += run / 2;
                run = 0;
            }
        }
        total += run / 2;
        return total;
    }

    static int count(String s) {
        int c = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'f') {
                c++;
            }
        }
        return c;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String top = br.readLine().trim();
            String bottom = br.readLine().trim();

            int diff = count(top) - count(bottom);
            int usable;
            if (diff >= 0) {
                usable = pairs(top);
            } else {
                usable = pairs(bottom);
                diff = -diff;
            }

            int answer = Math.max(diff - 2 * usable, diff % 2);
            out.append(answer).append("\n");
        }

        System.out.print(out);
    }
}
