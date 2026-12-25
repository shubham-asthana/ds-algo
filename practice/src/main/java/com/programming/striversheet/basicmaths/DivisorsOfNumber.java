package com.programming.striversheet.basicmaths;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DivisorsOfNumber {

    public static void main(String[] args) {
        for (int num : divisors1(36))
            System.out.print(num + " ");
        System.out.println();
        for (int num : divisors2(36))
            System.out.print(num + " ");
        System.out.println();
        for (int num : divisors3(36))
            System.out.print(num + " ");
    }

    // O(n)
    private static List<Integer> divisors1(int n) {
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0)
                res.add(i);
        }
        return res;
    }

    // O(sqrt(n)) + O(nlogn)
    private static List<Integer> divisors2(int n) {
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                res.add(i);
                if (n / i != i)
                    res.add(n / i);
            }
        }
        Collections.sort(res);
        return res;
    }

    // O(sqrt(n))
    private static List<Integer> divisors3(int n) {
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0)
                res.add(i);
        }

        for (int i = (int) Math.sqrt(n); i >= 1; i--) {
            if (n % i == 0)
                if (n / i != i)
                    res.add(n / i);
        }
        return res;
    }
}
