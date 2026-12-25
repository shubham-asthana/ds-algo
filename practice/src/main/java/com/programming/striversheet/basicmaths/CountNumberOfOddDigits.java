package com.programming.striversheet.basicmaths;

public class CountNumberOfOddDigits {

    public static void main(String[] args) {
        System.out.println(countOddDigit(25));
    }

    private static int countOddDigit(int n) {
        int count = 0;
        while (n > 0) {
            int digit = n % 10;
            if (digit % 2 != 0)
                count++;
            n /= 10;
        }
        return count;
    }
}
