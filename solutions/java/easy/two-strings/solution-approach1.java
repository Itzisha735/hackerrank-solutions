// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/two-strings/problem?isFullScreen=true
// Problem     Two Strings
// Difficulty  Easy
// Subdomain   Strings
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-18, 10:15 p.m.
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
     * Complete the 'twoStrings' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts following parameters:
     *  1. STRING s1
     *  2. STRING s2
     */

   public static String twoStrings(String s1, String s2) {
    boolean[] arr = new boolean[26];

    for (int i = 0; i < s1.length(); i++) {
        arr[s1.charAt(i) - 'a'] = true;
    }

    for (int i = 0; i < s2.length(); i++) {
        if (arr[s2.charAt(i) - 'a']) {
            return "YES";
        }
    }

    return "NO";
}

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int q = Integer.parseInt(bufferedReader.readLine().trim());

        for (int qItr = 0; qItr < q; qItr++) {
            String s1 = bufferedReader.readLine();

            String s2 = bufferedReader.readLine();

            String result = Result.twoStrings(s1, s2);

            bufferedWriter.write(result);
            bufferedWriter.newLine();
        }

        bufferedReader.close();
        bufferedWriter.close();
    }
}
