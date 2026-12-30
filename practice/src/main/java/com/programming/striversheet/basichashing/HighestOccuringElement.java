package com.programming.striversheet.basichashing;

import java.util.HashMap;
import java.util.Map;

public class HighestOccuringElement {

    public static void main(String[] args) {
        int[] nums = { 1, 3, 2, 2, 3, 3, 3 };
        System.out.println(mostFrequentElement1(nums));
        System.out.println(mostFrequentElement2(nums));
    }

    // O(n^2)
    private static int mostFrequentElement1(int[] nums) {
        int mostFreqCount = 0;
        int res = nums[0];
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j])
                    count++;
            }
            if (count > mostFreqCount || (count == mostFreqCount && nums[i] < res)) {
                mostFreqCount = count;
                res = nums[i];
            }
        }
        return res;
    }

    // O(n), S = O(n)
    private static int mostFrequentElement2(int[] nums) {
        int mostFreqCount = 0;
        int res = nums[0];
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);
            int count = freqMap.get(nums[i]);
            if (count > mostFreqCount || (count == mostFreqCount && nums[i] < res)) {
                mostFreqCount = count;
                res = nums[i];
            }
        }
        return res;
    }
}
