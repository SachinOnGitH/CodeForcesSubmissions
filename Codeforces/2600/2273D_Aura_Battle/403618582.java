// Codeforces: https://codeforces.com/contest/2273/D
// Problem: Aura Battle
// Submission: https://codeforces.com/contest/2273/submission/403618582
// Language: Java 21
// Submitted: 2026-12-25T16:29:06.000Z
// Rating: 2600
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int t = sc.nextInt(); t > 0; t--) {
            List<Integer> c = new ArrayList<>();
            for (int round = 0; round < 10; round++) {
                int a = 2858, b = 8574;
                if (round > 0) {
                    a = c.get(0);
                    b = c.get(c.size() - 1);
                }
                if (c.size() == 3) b = (c.get(1) + c.get(2)) / 2;
                if (c.size() == 4) {
                    a = (c.get(0) + c.get(1)) / 2 + 1;
                    b = (c.get(2) + c.get(3)) / 2;
                }
                System.out.println(a + " " + b);
                System.out.flush();
                int p = sc.nextInt();
                if (round == 0) {
                    for (int z : new int[]{a - p, a + p, b - p, b + p})
                        if (z >= 1 && z <= 10000 && Math.min(Math.abs(z - a), Math.abs(z - b)) == p && !c.contains(z)) c.add(z);
                } else {
                    List<Integer> left = new ArrayList<>();
                    for (int z : c)
                        if (Math.min(Math.abs(z - a), Math.abs(z - b)) == p) left.add(z);
                    c = left;
                }
            }
        }
    }
}
