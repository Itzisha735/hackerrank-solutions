// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/insertionsort1/problem?isFullScreen=true
// Problem     Insertion Sort - Part 1
// Difficulty  Easy
// Subdomain   Sorting
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-16, 10:42 p.m.
// ──────────────────────────────────────────────────

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Result {

    /*
     * Complete the 'insertionSort1' function below.
     *
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. INTEGER_ARRAY arr
     */

    public static void insertionSort1(int n, List<Integer> arr) {
    
    int value = arr.get(n - 1);
    int i = n - 2;

    while (i >= 0 && arr.get(i) > value) {

        arr.set(i + 1, arr.get(i));

        for (int j = 0; j < n; j++) {
            System.out.print(arr.get(j) + " ");
        }
        System.out.println();

        i--;
    }

    arr.set(i + 1, value);

    for (int j = 0; j < n; j++) {
        System.out.print(arr.get(j) + " ");
    }
    System.out.println();

    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        String[] arrTemp = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        List<Integer> arr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int arrItem = Integer.parseInt(arrTemp[i]);
            arr.add(arrItem);
        }

        Result.insertionSort1(n, arr);

        bufferedReader.close();
    }
}
