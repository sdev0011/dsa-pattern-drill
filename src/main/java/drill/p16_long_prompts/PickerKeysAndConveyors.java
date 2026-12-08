package drill.p16_long_prompts;

import java.util.*;
import drill.common.*;

/*
 * Picker, keys, and conveyors  (Google-style, Hard)
 * Long prompt: more than one pattern hides in this paragraph.
 *
 * A warehouse grid is at most 100 by 100. Cells are open, blocked, a door, or a key. There
 * are at most 10 key types; a door of type t opens only if the picker has already picked up
 * a key of type t. Keys stay collected. Movement into an adjacent open cell costs 1. The
 * picker starts at S and must reach the packing station P. That is the first question:
 * minimum time, or -1. After you describe that search, the grid changes. Keys and doors
 * disappear, but some open edges become one-way conveyors of cost 0 while walking still
 * costs 1. Second question: minimum time on that conveyor grid. An intern used one BFS for
 * both questions. Explain which question that BFS gets wrong and what you run instead. You
 * do not need to mix keys and conveyors in a single search unless you have already finished
 * both.
 *
 * WHAT TO IMPLEMENT
 * The warehouse grid is given as strings: '#' is blocked, '.' is open, 'S' is the start and
 * 'P' is the packing station.
 *
 * minTimeWithKeys(grid): cells 'a' to 'j' are keys, which you pick up by stepping on them
 * and keep forever. Cells 'A' to 'J' are doors you can enter only if you hold the matching
 * lowercase key. Each move to a neighbouring cell costs 1. Return the minimum number of
 * moves from S to P, or -1.
 *
 * minTimeWithConveyors(grid): no keys or doors. The cells '>', '<', '^' and 'v' are
 * conveyors: moving out of one in its arrow's direction costs 0, and every other move costs
 * 1. Return the minimum cost from S to P, or -1.
 *
 * EXAMPLES
 *   Example 1
 *     minTimeWithKeys({"S.A.P",
 *                      "a####"})  -> 6
 *     minTimeWithKeys({"SAP"})   -> -1   (no key for door A)
 *     Explanation: To pass door A you first step down onto key a, then come back up
 *     and walk across. That takes 6 moves. On the conveyor row only the first step
 *     costs anything.
 *
 *   Example 2
 *     minTimeWithConveyors({"S>>>P"}) -> 1
 *     minTimeWithConveyors({"S<<<P"}) -> 4   (walking against the belts costs 1 each)
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 100
 *   - exactly one 'S' and one 'P'
 *   - keys and doors use only 'a'-'j' and 'A'-'J'
 *
 * BEFORE YOU TYPE
 * Questions this paragraph asks (one line each, mapped to a subpattern):
 *   1.
 *   2.
 *   3.
 * Solve order:
 * Complexity:
 */
public class PickerKeysAndConveyors {
    public int minTimeWithKeys(String[] grid) {
        throw new UnsupportedOperationException("TODO");
    }
    public int minTimeWithConveyors(String[] grid) {
        throw new UnsupportedOperationException("TODO");
    }
}
