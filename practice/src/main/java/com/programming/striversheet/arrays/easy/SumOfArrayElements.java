package com.programming.striversheet.arrays.easy;

public class SumOfArrayElements {

    public static void main(String[] args) {
        int[] arr = { 1, 2, 1, 1, 5, 1 };
        System.out.println(sum(arr, 6));
    }

    // O(n)
    private static int sum(int[] arr, int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
