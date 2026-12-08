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
 * CONTRACT FOR THIS FILE
 * grid rows are strings. '#' blocked, '.' open, 'S' start, 'P' packing station (both open).
 * minTimeWithKeys: 'a'..'j' are keys (picked up by stepping on them, kept forever);
 * 'A'..'J' are doors, enterable only with the matching key. Each move to an adjacent cell
 * costs 1. Return the minimum moves from S to P, or -1.
 * minTimeWithConveyors: no keys or doors. '>', '<', '^', 'v' are open conveyor cells:
 * moving OUT of one in its arrow direction costs 0; every other move costs 1. Return the
 * minimum cost from S to P, or -1.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  grid = {"S.A.P", "a####"}
 *     Output: 6
 *
 *   Example 2
 *     Input:  grid = {"SAP"}
 *     Output: -1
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
