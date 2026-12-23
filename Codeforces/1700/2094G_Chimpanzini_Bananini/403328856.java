// Codeforces: https://codeforces.com/contest/2094/G
// Problem: Chimpanzini Bananini
// Submission: https://codeforces.com/contest/2094/submission/403328856
// Language: Java 21
// Submitted: 2026-12-23T08:04:04.000Z
// Rating: 1700
import java.util.Scanner;
import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t > 0) {
            int q = sc.nextInt();

            ArrayDeque<Long> forward = new ArrayDeque<>();
            ArrayDeque<Long> backward = new ArrayDeque<>();

            long sum = 0;
            long n = 0;
            long rizz = 0;
            long reverseRizz = 0;

            for (int i = 0; i < q; i++) {
                int s = sc.nextInt();

                if (s == 1) {
                    long x = forward.pollLast();
                    forward.addFirst(x);

                    backward.pollFirst();
                    backward.addLast(x);

                    rizz = rizz + sum - n * x;
                    reverseRizz = reverseRizz - sum + n * x;
                } else if (s == 2) {
                    ArrayDeque<Long> tempArray = forward;
                    forward = backward;
                    backward = tempArray;

                    long tempRizz = rizz;
                    rizz = reverseRizz;
                    reverseRizz = tempRizz;
                } else {
                    long k = sc.nextLong();
                    n++;

                    forward.addLast(k);
                    backward.addFirst(k);

                    rizz = rizz + n * k;
                    reverseRizz = reverseRizz + sum + k;
                    sum = sum + k;
                }

                System.out.println(rizz);
            }

            t--;
        }
    }
}
