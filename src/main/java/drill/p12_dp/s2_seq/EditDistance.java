package drill.p12_dp.s2_seq;

import java.util.*;
import drill.common.*;

/*
 * Edit Distance  (Hard)
 * Pattern: Dynamic programming  >  Sequences and two strings
 *
 * PROBLEM
 * Given two strings a and b, return the minimum number of operations to turn a into b. The
 * allowed operations are: insert one character, delete one character, or replace one
 * character.
 *
 * HINT
 * Minimum inserts, deletes, and replacements. Base row and column are the distances to the
 * empty string. A match costs 0, not 1.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  a = "horse", b = "ros"
 *     Output: 3
 *     Explanation: horse -> rorse (replace h with r) -> rose (delete r) -> ros (delete
 *     e): 3 operations.
 *
 *   Example 2
 *     Input:  a = "intention", b = "execution"
 *     Output: 5
 *
 * CONSTRAINTS
 *   - 0 <= a.length, b.length <= 500
 *   - lowercase English letters
 *
 * Target: O(nm) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You must return the subsequence, not its length. Parent pointers or a predecessor index,
 * then walk backward. The tails array still does not store the answer.
 *   Which line of your code breaks?
 */
public class EditDistance {
    public int minDistance(String a, String b) {
        throw new UnsupportedOperationException("TODO");
    }
}
