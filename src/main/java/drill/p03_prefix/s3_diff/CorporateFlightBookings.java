package drill.p03_prefix.s3_diff;

import java.util.*;
import drill.common.*;

/*
 * Corporate Flight Bookings  (Medium)
 * Pattern: Prefix and difference  >  Difference array
 *
 * PROBLEM
 * Flights are numbered 1..n. bookings[i] = {first, last, seats} books seats on every flight
 * in [first, last]. Return answer[i] = total seats on flight i + 1.
 *
 * NOTE
 * Bookings add seats on inclusive flight ranges. Same template, different noun. If you do
 * not recognize it in 20 seconds, redo Range Addition.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  bookings = {{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, n = 5
 *     Output: {10, 55, 45, 25, 25}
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
