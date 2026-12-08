package drill.p03_prefix.s3_diff;

import java.util.*;
import drill.common.*;

/*
 * Maximum Population Year  (Easy)
 * Pattern: Prefix and difference  >  Difference array
 *
 * People are alive on an inclusive year range. The years are dense and tiny. A difference
 * array of size 101 is the whole solution. Also write it as a sweep so both templates stay
 * linked.
 *
 * CONTRACT
 * logs[i] = {birth, death}; the person is alive in every year from birth to death - 1
 * inclusive. Years are in 1950..2050. Return the earliest year with the most people alive.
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
