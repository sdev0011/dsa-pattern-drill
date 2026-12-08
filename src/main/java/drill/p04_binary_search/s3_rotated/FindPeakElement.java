package drill.p04_binary_search.s3_rotated;

import java.util.*;
import drill.common.*;

/*
 * Find Peak Element  (Medium)
 * Pattern: Binary search  >  Rotated, peak, one-sided
 *
 * PROBLEM
 * A peak is an element strictly greater than both of its neighbours. Imagine nums[-1] and
 * nums[n] as minus infinity, so the first and last elements only need to beat one
 * neighbour. No two neighbours are equal.
 *
 * Return the index of any peak in O(log n). If there are several peaks, any one is
 * accepted.
 *
 * HINT
 * Any index strictly greater than its neighbors. A rising mid means the peak is to the
 * right. The array may be unsorted; the slope is what is monotonic.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 3, 1}
 *     Output: 2
 *     Explanation: 3 at index 2 is greater than 2 on its left and 1 on its right.
 *
 *   Example 2
 *     Input:  nums = {1, 2, 1, 3, 5, 6, 4}
 *     Output: 1 or 5 (either peak)
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 1000
 *   - -2^31 <= nums[i] <= 2^31 - 1
 *   - nums[i] != nums[i + 1]
 *
 * Target: O(log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Two rotations, or an unsorted array that merely has a local peak. The half-selection
 * proof is gone.
 *   Which line of your code breaks?
 */
public class FindPeakElement {
    public int findPeakElement(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
