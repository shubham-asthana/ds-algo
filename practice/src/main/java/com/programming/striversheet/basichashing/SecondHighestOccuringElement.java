package com.programming.striversheet.basichashing;

import java.util.HashMap;
import java.util.Map;

public class SecondHighestOccuringElement {

    public static void main(String[] args) {
        int[] nums = { 4, 2, 2, 2, 1, 3, 3, 3 };
        System.out.println(secondMostFrequentElement1(nums));
        System.out.println(secondMostFrequentElement2(nums));
    }

    // O(n^2)
    private static int secondMostFrequentElement1(int[] nums) {
        int mostFreq = 0, secondMost = 0;
        int mostFreqEl = -1, res = -1;
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == nums[i])
                    count++;
            }
            if (count > mostFreq) {
                secondMost = mostFreq;
                res = mostFreqEl;
                mostFreq = count;
                mostFreqEl = nums[i];
            } else if (count == mostFreq) {
                mostFreqEl = Math.min(mostFreqEl, nums[i]);
            } else if (count > secondMost) {
                secondMost = count;
                res = nums[i];
            } else if (count == secondMost) {
                res = Math.min(res, nums[i]);
            }
        }
        return res;
    }

    // O(n), S = O(k)
    private static int secondMostFrequentElement2(int[] nums) {
        int mostFreq = 0, secondMost = 0;
        int mostFreqEl = -1, res = -1;
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++)
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int count = entry.getValue();
            if (count > mostFreq) {
                secondMost = mostFreq;
                res = mostFreqEl;
                mostFreq = count;
                mostFreqEl = entry.getKey();
            } else if (count == mostFreq) {
                mostFreqEl = Math.min(mostFreqEl, entry.getKey());
            } else if (count > secondMost) {
                secondMost = count;
                res = entry.getKey();
            } else if (count == secondMost) {
                res = Math.min(res, entry.getKey());
            }
        }
        return res;
    }
}
