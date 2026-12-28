package com.programming.striversheet.arrays.easy;

public class ReverseArray {

    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 4, 5 };
        for (int num : reverse1(arr1))
            System.out.print(num + " ");
        System.out.println();
        int[] arr2 = { 1, 2, 3, 4, 5 };
        for (int num : reverse2(arr2))
            System.out.print(num + " ");
    }

    private static int[] reverse1(int[] arr) {
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            res[i] = arr[arr.length - 1 - i];
        }
        return res;
    }

    private static int[] reverse2(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return arr;
    }
}
