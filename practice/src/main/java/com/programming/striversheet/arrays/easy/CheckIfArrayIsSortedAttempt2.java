package com.programming.striversheet.arrays.easy;

public class CheckIfArrayIsSortedAttempt2 {

    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 4, 3, -2, 4 };
        int[] arr2 = { 1, 1, 2, 3, 4, 4, 5 };
        System.out.println(isSorted(arr1));
        System.out.println(isSorted(arr2));
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1])
                return false;
        }
        return true;
    }
}
