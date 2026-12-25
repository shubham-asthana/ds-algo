package com.programming.striversheet.basicmaths;

public class LCM {

    public static void main(String[] args) {
        System.out.println(lcm1(4, 6));
        System.out.println(lcm(4, 6));
    }

    // Brute - O(n1 * n2)
    private static int lcm1(int n1, int n2) {
        if (n1 == 0 || n2 == 0)
            return 0;

        int candidate = Math.max(n1, n2);
        while (true) {
            if (candidate % n1 == 0 && candidate % n2 == 0) {
                return candidate;
            }
            candidate++;
        }
    }

    // O(log(min(a,b))) => LCM * GCD = n1 * n2
    private static int lcm(int n1, int n2) {
        if (n1 == 0 || n2 == 0)
            return 0;

        int gcd = gcd(n1, n2);
        return (n1 / gcd) * n2; // divide first to avoid overflow issues
    }

    private static int gcd(int n1, int n2) {
        while (n1 > 0 && n2 > 0) {
            if (n1 > n2)
                n1 %= n2;
            else
                n2 %= n1;
        }
        return n1 == 0 ? n2 : n1;
    }
}
