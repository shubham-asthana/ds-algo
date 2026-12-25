package com.programming.striversheet.basicmaths;

public class LargestDigit {

    public static void main(String[] args) {
        System.out.println(largestDigit(199));
    }

    private static int largestDigit(int n) {
        int largest = 0;
        while (n > 0) {
            int digit = n % 10;
            largest = Math.max(largest, digit);
            n /= 10;
        }
        return largest;
    }
}
