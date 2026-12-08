package drill.p03_prefix.s3_diff;

import java.util.*;
import drill.common.*;

/*
 * Car Pooling  (Medium)
 * Pattern: Prefix and difference  >  Difference array
 *
 * PROBLEM
 * trips[i] = {passengers, from, to}: they ride on the half-open stretch [from, to). Return
 * true if the car never carries more than capacity. Locations can be as large as 1e9 (do
 * not allocate a cell per mile).
 *
 * NOTE
 * Trips add passengers on a half-open road [from, to). Capacity must hold at every point.
 * Times are sparse: sort events, do not allocate a cell per mile.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  trips = {{2, 1, 5}, {3, 3, 7}}, capacity = 4
 *     Output: false
 *
 *   Example 2
 *     Input:  trips = {{2, 1, 5}, {3, 3, 7}}, capacity = 5
 *     Output: true
 *
 * CONSTRAINTS
 *   - 1 <= trips.length <= 1000
 *   - 1 <= passengers <= 100
 *   - 0 <= from < to <= 10^9
 *   - 1 <= capacity <= 10^5
 *
 * Target: O(n log n) time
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
public class CarPooling {
    public boolean carPooling(int[][] trips, int capacity) {
        throw new UnsupportedOperationException("TODO");
    }
}
