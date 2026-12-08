package drill.p03_prefix.s3_diff;

import java.util.*;
import drill.common.*;

/*
 * Maximum Population Year  (Easy)
 * Pattern: Prefix and difference  >  Difference array
 *
 * PROBLEM
 * logs[i] = {birth, death}; the person is alive in every year from birth to death - 1
 * inclusive. Years are in 1950..2050. Return the earliest year with the most people alive.
 *
 * NOTE
 * People are alive on an inclusive year range. The years are dense and tiny. A difference
 * array of size 101 is the whole solution. Also write it as a sweep so both templates stay
 * linked.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  logs = {{1993, 1999}, {2000, 2010}}
 *     Output: 1993
 *
 *   Example 2
 *     Input:  logs = {{1950, 1961}, {1960, 1971}, {1970, 1981}}
 *     Output: 1960
 *
 * CONSTRAINTS
 *   - 1 <= logs.length <= 100
 *   - 1950 <= birth < death <= 2050
 *
 * Target: O(n + Y) time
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
public class MaximumPopulationYear {
    public int maximumPopulation(int[][] logs) {
        throw new UnsupportedOperationException("TODO");
    }
}
