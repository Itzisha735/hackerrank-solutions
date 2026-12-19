// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/queue-using-two-stacks/problem?isFullScreen=true
// Problem     Queue using Two Stacks
// Difficulty  Medium
// Subdomain   Queues
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-19, 09:57 p.m.
// ──────────────────────────────────────────────────

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;


import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        int q = sc.nextInt();

        while (q-- > 0) {
            int type = sc.nextInt();

            if (type == 1) {
                int x = sc.nextInt();
                s1.push(x);
            }
            else if (type == 2) {
                if (s2.isEmpty()) {
                    while (!s1.isEmpty()) {
                        s2.push(s1.pop());
                    }
                }
                s2.pop();
            }
            else if (type == 3) {
                if (s2.isEmpty()) {
                    while (!s1.isEmpty()) {
                        s2.push(s1.pop());
                    }
                }
                System.out.println(s2.peek());
            }
        }

        sc.close();
    }
}
