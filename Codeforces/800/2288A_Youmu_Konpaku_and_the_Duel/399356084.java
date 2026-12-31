// Codeforces: https://codeforces.com/contest/2288/A
// Problem: Youmu Konpaku and the Duel
// Submission: https://codeforces.com/contest/2288/submission/399356084
// Language: Java 21
// Submitted: 2026-11-21T14:38:43.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        int limit = 300;
        long[] taper = new long[limit + 1];
        for (int moves = 1; moves <= limit; moves++) {
            for (int charges = 0; charges <= moves; charges++) {
                int attacks = moves - charges;
                int stacks = charges;
                long damage = 0;
                for (int k = 0; k < attacks; k++) {
                    damage += 1 + stacks;
                    if (stacks > 0) stacks--;
                }
                taper[moves] = Math.max(taper[moves], damage);
            }
        }

        while (t-- > 0) {
            int yanhee = sc.nextInt();
            int reira = 1;
            while (taper[reira] < yanhee) reira++;
            System.out.println(reira);
        }
    }
}
