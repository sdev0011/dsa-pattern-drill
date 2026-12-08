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
 * WHAT TO IMPLEMENT
 * Each event is {user, device, time}. Two users are linked if they ever used the same
 * device, and links chain together: a ring is a group of users connected this way.
 *
 * For each ring, look at that ring's events sorted by time. Return the shortest span
 * time[right] - time[left] of a window (both ends included) whose events come from at least
 * k different users, or -1 if the ring has fewer than k users. Order the answers by each
 * ring's smallest user id.
 *
 * EXAMPLES
 *   Example 1
 *     events = {{1, 100, 10}, {2, 100, 20}, {3, 200, 30}, {2, 200, 15}, {4, 300, 5}, {1, 100, 40}}
 *     shortestWindows(events, 2) -> {5, -1}
 *     shortestWindows(events, 3) -> {20, -1}
 *     Explanation: Users 1, 2 and 3 form one ring through devices 100 and 200. Its
 *     events at times 10 (user 1) and 15 (user 2) give a span of 5. User 4 is alone,
 *     so that ring's answer is -1.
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
