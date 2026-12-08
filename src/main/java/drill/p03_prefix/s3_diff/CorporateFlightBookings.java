package drill.p03_prefix.s3_diff;

import java.util.*;
import drill.common.*;

/*
 * Corporate Flight Bookings  (Medium)
 * Pattern: Prefix and difference  >  Difference array
 *
 * PROBLEM
 * There are n flights, numbered 1 to n. Each booking {first, last, seats} reserves that
 * many seats on every flight from first to last, inclusive.
 *
 * Return an array answer of length n where answer[i] is the total number of seats reserved
 * on flight i + 1.
 *
 * HINT
 * Bookings add seats on inclusive flight ranges. Same template, different noun. If you do
 * not recognize it in 20 seconds, redo Range Addition.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  bookings = {{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, n = 5
 *     Output: {10, 55, 45, 25, 25}
 *     Explanation: Flight 1 gets 10. Flight 2 gets 10 + 20 + 25 = 55. Flight 3 gets 20
 *     + 25 = 45. Flights 4 and 5 get 25 each.
 *
 *   Example 2
 *     Input:  bookings = {{1, 2, 10}, {2, 2, 15}}, n = 2
 *     Output: {10, 25}
 *
 * CONSTRAINTS
 *   - 1 <= n <= 2 * 10^4
 *   - 1 <= bookings.length <= 2 * 10^4
 *   - 1 <= first <= last <= n
 *   - 1 <= seats <= 10^4
 *
 * Target: O(n + bookings) time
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
public class CorporateFlightBookings {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        throw new UnsupportedOperationException("TODO");
    }
}
