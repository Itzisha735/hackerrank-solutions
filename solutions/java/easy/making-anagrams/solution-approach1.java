// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/making-anagrams/problem?isFullScreen=true
// Problem     Making Anagrams
// Difficulty  Easy
// Subdomain   Strings
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-15, 10:16 p.m.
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
     * Complete the 'makingAnagrams' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. STRING s1
     *  2. STRING s2
     */

    public static int makingAnagrams(String s1, String s2) {
    int[] arr = new int[26];

    for (int i = 0; i < s1.length(); i++) {
        arr[s1.charAt(i) - 'a']++;
    }

    for (int i = 0; i < s2.length(); i++) {
        arr[s2.charAt(i) - 'a']--;
    }

    int count = 0;

    for (int i = 0; i < 26; i++) {
        count += Math.abs(arr[i]);
    }

    return count;
}


    }


public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s1 = bufferedReader.readLine();

        String s2 = bufferedReader.readLine();

        int result = Result.makingAnagrams(s1, s2);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
