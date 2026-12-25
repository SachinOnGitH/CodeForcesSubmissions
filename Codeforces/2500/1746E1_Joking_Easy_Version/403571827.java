// Codeforces: https://codeforces.com/contest/1746/E1
// Problem: Joking (Easy Version)
// Submission: https://codeforces.com/contest/1746/submission/403571827
// Language: Java 21
// Submitted: 2026-12-25T07:29:07.000Z
// Rating: 2500
import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        int n = sc.nextInt();
        List<Integer> a = new ArrayList<>(), b = new ArrayList<>();
        for (int i = 1; i <= n; i++) a.add(i);
        while (a.size() + b.size() > 2) {
            int x = (a.size() + 1) / 2, y = b.size() / 2;
            if (a.size() == 2 && b.size() == 1) {
                x = 2;
                y = 0;
            }
            out.print("? " + (x + y));
            for (int v : a.subList(0, x)) out.print(" " + v);
            for (int v : b.subList(0, y)) out.print(" " + v);
            out.println();
            out.flush();
            List<Integer> na = new ArrayList<>(), nb;
            if (sc.next().equals("YES")) {
                na.addAll(a.subList(0, x));
                na.addAll(b.subList(0, y));
                nb = new ArrayList<>(a.subList(x, a.size()));
            } else {
                na.addAll(a.subList(x, a.size()));
                na.addAll(b.subList(y, b.size()));
                nb = new ArrayList<>(a.subList(0, x));
            }
            a = na;
            b = nb;
        }
        a.addAll(b);
        for (int v : a) {
            out.println("! " + v);
            out.flush();
            if (sc.next().equals(":)")) break;
        }
    }
}
