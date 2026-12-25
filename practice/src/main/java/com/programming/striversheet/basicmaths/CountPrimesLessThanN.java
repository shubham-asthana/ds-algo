package com.programming.striversheet.basicmaths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountPrimesLessThanN {

    public static void main(String[] args) {
        System.out.println(countPrimes(10));
        System.out.println(getPrimesLessThanN(10));
        System.out.println(countPrimesSieveofEratosthenes(10));
    }

    private static int countPrimes(int n) {
        int primes = 0;
        for (int i = 1; i < n; i++) {
            if (isPrime(i))
                primes++;
        }
        return primes;
    }

    private static boolean isPrime(int num) {
        if (num == 0 || num == 1)
            return false;
        int factors = 0;
        for (int i = 1; i * i <= num; i++) {
            if (num % i == 0) {
                factors++;
                if (num / i != i)
                    factors++;
            }
        }
        return factors == 2;
    }

    // Sieve of eratosthenes - O(n * log(log n))
    private static int getPrimesLessThanN(int n) {
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (isPrime[i])
                primes.add(i);
        }
        return primes.size();
    }

    private static int countPrimesSieveofEratosthenes(int n) {
        if (n <= 2)
            return 0;

        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i)
                    isPrime[j] = false;
            }
        }

        int primes = 0;
        for (int i = 2; i < n; i++) {
            if (isPrime[i])
                primes++;
        }
        return primes;
    }
}
