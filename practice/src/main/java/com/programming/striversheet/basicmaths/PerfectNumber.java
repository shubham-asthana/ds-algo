package com.programming.striversheet.basicmaths;

public class PerfectNumber {

    public static void main(String[] args) {
        System.out.println(isPerfect(4));
    }

    private static boolean isPerfect(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0)
                sum += i;
        }
        return sum == n;
    }
}
