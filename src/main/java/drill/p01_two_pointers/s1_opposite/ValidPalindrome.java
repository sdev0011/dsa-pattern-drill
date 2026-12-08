package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import drill.common.*;

/*
 * Valid Palindrome  (Easy)
 * Pattern: Two pointers  >  Opposite ends
 *
 * PROBLEM
 * A phrase is a palindrome if, after you convert all uppercase letters to lowercase and
 * remove every character that is not a letter or a digit, it reads the same forward and
 * backward.
 *
 * Given a string s, return true if it is a palindrome under that rule, and false otherwise.
 * A string that has no letters or digits at all counts as a palindrome.
 *
 * HINT
 * Ignore non-alphanumeric characters and case. Advance the end that fails the predicate.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "A man, a plan, a canal: Panama"
 *     Output: true
 *     Explanation: After cleaning, the string is "amanaplanacanalpanama", which reads
 *     the same in both directions.
 *
 *   Example 2
 *     Input:  s = "race a car"
 *     Output: false
 *
 * CONSTRAINTS
 *   - 1 <= s.length <= 2 * 10^5
 *   - s holds printable ASCII characters
 *
 * Target: O(n) time, O(1) extra
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Drop the sorted guarantee. The opposite-ends template is no longer valid; say which
 * pattern replaces it.
 *   Which line of your code breaks?
 */
public class ValidPalindrome {
    public boolean isPalindrome(String s) {
        throw new UnsupportedOperationException("TODO");
    }
}
