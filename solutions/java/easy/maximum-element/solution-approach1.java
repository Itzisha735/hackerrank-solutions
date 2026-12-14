// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/maximum-element/problem?isFullScreen=true
// Problem     Maximum Element
// Difficulty  Easy
// Subdomain   Stacks
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-14, 09:48 p.m.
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
     * Complete the 'getMax' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts STRING_ARRAY operations as parameter.
     */

    public static List<Integer> getMax(List<String> operations) {
    Stack<Integer> stack = new Stack<>();
        Stack<Integer> maxStack = new Stack<>();

        List<Integer> result = new ArrayList<>();

        for (String op : operations) {
            String[] parts = op.split(" ");

            int type = Integer.parseInt(parts[0]);

            if (type == 1) {
                int x = Integer.parseInt(parts[1]);

                stack.push(x);

                if (maxStack.isEmpty() || x >= maxStack.peek()) {
                    maxStack.push(x);
                }
            }
            else if (type == 2) {
                int removed = stack.pop();

                if (removed == maxStack.peek()) {
                    maxStack.pop();
                }
            }
            else if (type == 3) {
                result.add(maxStack.peek());
            }
        }

        return result;
    }

    }
public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<String> ops = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String opsItem = bufferedReader.readLine();
            ops.add(opsItem);
        }

        List<Integer> res = Result.getMax(ops);

        for (int i = 0; i < res.size(); i++) {
            bufferedWriter.write(String.valueOf(res.get(i)));

            if (i != res.size() - 1) {
                bufferedWriter.write("\n");
            }
        }

        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
