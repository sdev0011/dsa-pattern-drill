package drill.p03_prefix.s3_diff;

import java.util.*;
import drill.common.*;

/*
 * Range Addition  (Medium)
 * Pattern: Prefix and difference  >  Difference array
 *
 * Start from a zero array of length n. Apply inclusive range adds. Return the array. n and
 * the update count can both be large, so do not loop each range.
 *
 * CONTRACT
 * Start from length zeros. Each update {l, r, v} adds v to every index in [l, r] inclusive.
 * Return the array.
 *
 * Target: O(n + updates) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the array after every prefix of the update list, online. One difference array no
 * longer answers that; apply updates in order or use a tree.
 *   Which line of your code breaks?
 */
public class RangeAddition {
    public int[] getModifiedArray(int length, int[][] updates) {
        throw new UnsupportedOperationException("TODO");
    }
}
