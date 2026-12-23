// Codeforces: https://codeforces.com/contest/2156/E
// Problem: Best Time to Buy and Sell Stock
// Submission: https://codeforces.com/contest/2156/submission/403346770
// Language: Java 21
// Submitted: 2026-12-23T11:44:20.000Z
// Rating: 2500
import java.util.Scanner;
public class Main {
    static int[] a;
    static int n;
    static int[] find(long x, int skip) {
        int[] left1 = new int[n];
        int[] left2 = new int[n];
        int first = -1;
        int second = -1;
        for (int i = 0; i < n; i++) {
            left1[i] = first;
            left2[i] = second;
            if (i == skip) {
                continue;
            }
            if (first == -1 || a[i] < a[first]) {
                second = first;
                first = i;
            } else if (second == -1 || a[i] < a[second]) {
                second = i;
            }
        }
        first = -1;
        second = -1;
        for (int i = n - 1; i >= 0; i--) {
            if (i == skip) {
                continue;
            }
            int[] near = {left1[i], left2[i], first, second};
            int p = -1;
            for (int k = 0; k < 4; k++) {
                int j = near[k];
                if (j == -1) {
                    continue;
                }
                long difference;
                if (k < 2) {
                    difference = a[i] - a[j];
                } else {
                    difference = a[j] - a[i];
                }
                if (difference >= x) {
                    if (p == -1) {
                        p = j;
                    } else {
                        return new int[]{i, p, j};
                    }
                }
            }
            if (first == -1 || a[i] > a[first]) {
                second = first;
                first = i;
            } else if (second == -1 || a[i] > a[second]) {
                second = i;
            }
        }
        return null;
    }
    static boolean alexWins(long x) {
        int[] bad = find(x, -1);
        if (bad == null) {
            return false;
        }
        for (int k = 0; k < 3; k++) {
            if (find(x, bad[k]) == null) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            n = sc.nextInt();
            a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            long low = -1000000000;
            long high = 1000000000;
            while (low < high) {
                long mid = low + (high - low + 1) / 2;
                if (alexWins(mid)) {
                    low = mid;
                } else {
                    high = mid - 1;
                }
            }
            System.out.println(low);
            t--;
        }
    }
}
