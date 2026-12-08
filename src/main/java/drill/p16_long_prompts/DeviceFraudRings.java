package drill.p16_long_prompts;

import java.util.*;
import drill.common.*;

/*
 * Device fraud rings  (Amazon-style, Hard)
 * Long prompt: more than one pattern hides in this paragraph.
 *
 * The risk team has a log of n events, n up to 100,000. Each event is a user id, a device
 * id, and a timestamp. Two users are linked, transitively, when they appear on the same
 * device anywhere in the log. A fraud ring is one connected component of users. For each
 * ring, sort that ring's events by time and find the shortest time window that contains
 * events from at least K distinct users of that ring. Windows are inclusive on both ends.
 * If a ring has fewer than K users in total, its answer is -1. Return the answers in a
 * stable order of your choosing, but document it. A teammate built an edge between every
 * pair of users on a device and then ran DFS. Explain the input that makes that
 * construction fail the time limit, and replace it. K is small, at most 50, but you should
 * not need that for the complexity you quote.
 *
 * CONTRACT FOR THIS FILE
 * events[i] = {user, device, time}. Users are linked (transitively) when they appear on the
 * same device. A ring is a connected component of users. For each ring, consider that
 * ring's events sorted by time and return the shortest span time[right] - time[left] of a
 * window (inclusive) containing events of at least k distinct users; -1 if the ring has
 * fewer than k users.
 * Output order: rings sorted by their smallest user id. Do not build an edge between every
 * pair of users on a device.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  events = EVENTS, k = 2
 *     Output: {5, -1}
 *
 *   Example 2
 *     Input:  events = EVENTS, k = 3
 *     Output: {20, -1}
 *
 * CONSTRAINTS
 *   - 1 <= events.length <= 10^5
 *   - 0 <= user, device, time <= 10^9
 *   - 1 <= k <= 50
 *
 * BEFORE YOU TYPE
 * Questions this paragraph asks (one line each, mapped to a subpattern):
 *   1.
 *   2.
 *   3.
 * Solve order:
 * Complexity:
 */
public class DeviceFraudRings {
    public long[] shortestWindows(int[][] events, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
