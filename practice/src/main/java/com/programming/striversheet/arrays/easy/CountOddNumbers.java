package com.programming.striversheet.arrays.easy;

public class CountOddNumbers {

    public static void main(String[] args) {
        int[] arr = { 1, 2, 1, -1, 5, 1 };
        System.out.println(countOdd1(arr, 6));
        System.out.println(countOdd2(arr, 6));
    }

    // O(n)
    private static int countOdd1(int[] arr, int n) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 != 0)
                count++;
        }
        return count;
    }

    // O(n) - Uses Bitwise AND - &
    private static int countOdd2(int[] arr, int n) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            if ((arr[i] & 1) == 1)
                count++;
        }
        return count;
    }
}
