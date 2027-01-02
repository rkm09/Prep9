package daily.easy;

import java.util.*;

public class SecondLargest1796 {
    static void main() {
        String s = "dfa12321afd";
        String s1 = "abc1111";
        System.out.println(secondHighest(s));
        System.out.println(secondHighest(s1));
    }

//    direct simulation; time: O(n), space: O(1)
    public static int secondHighest(String s) {
        int first = -1, second = -1;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int num = c - '0';
                if (num > first) {
                    second = first;
                    first = num;
                } else if (num < first && num > second)
                    second = num;
            }
        }

        return second;
    }

//     set; not needed! time: O(n), space: O(n)
    public static int secondHighest1(String s) {
        Set<Integer> set = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int a = c - '0';
                set.add(a);
            }
        }
        int first = -1, second = -1;
        for (int k : set) {
            if (k > first) {
                second = first;
                first = k;
            }
        }

        return second;
    }
}

/*
Given an alphanumeric string s, return the second-largest numerical digit that appears in s, or -1 if it does not exist.
An alphanumeric string is a string consisting of lowercase English letters and digits.
Example 1:
Input: s = "dfa12321afd"
Output: 2
Explanation: The digits that appear in s are [1, 2, 3]. The second-largest digit is 2.
Example 2:
Input: s = "abc1111"
Output: -1
Explanation: The digits that appear in s are [1]. There is no second-largest digit.

Constraints:
1 <= s.length <= 500
s consists of only lowercase English letters and digits.
 */