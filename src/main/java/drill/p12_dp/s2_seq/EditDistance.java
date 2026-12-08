package drill.p12_dp.s2_seq;

import java.util.*;
import drill.common.*;

/*
 * Edit Distance  (Hard)
 * Pattern: Dynamic programming  >  Sequences and two strings
 *
 * PROBLEM
 * Return the minimum number of single-character inserts, deletes and replacements turning a
 * into b.
 *
 * NOTE
 * Minimum inserts, deletes, and replacements. Base row and column are the distances to the
 * empty string. A match costs 0, not 1.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  a = "horse", b = "ros"
 *     Output: 3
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
