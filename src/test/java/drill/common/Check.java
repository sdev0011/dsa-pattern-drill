package drill.common;

import java.util.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Order-insensitive comparisons for questions that say "any order". */
public final class Check {
    private Check() {}

    /** Rows as lists: rows(new int[]{1,2}, new int[]{3}). */
    public static List<List<Integer>> rows(int[]... rows) {
        List<List<Integer>> out = new ArrayList<>();
        for (int[] r : rows) { List<Integer> l = new ArrayList<>(); for (int x : r) l.add(x); out.add(l); }
        return out;
    }

    /** Same rows, any row order; order inside a row matters. */
    public static void sameRows(List<List<Integer>> expected, List<List<Integer>> actual) {
        assertEquals(sortOuter(expected), sortOuter(actual));
    }

    /** Same rows, any row order, any order inside a row. */
    public static void sameRowsAnyInner(List<List<Integer>> expected, List<List<Integer>> actual) {
        List<List<Integer>> e = new ArrayList<>(), a = new ArrayList<>();
        for (List<Integer> r : expected) { List<Integer> c = new ArrayList<>(r); Collections.sort(c); e.add(c); }
        for (List<Integer> r : actual) { List<Integer> c = new ArrayList<>(r); Collections.sort(c); a.add(c); }
        assertEquals(sortOuter(e), sortOuter(a));
    }

    /** Same strings, any order. */
    public static void sameStrings(Collection<String> expected, Collection<String> actual) {
        List<String> e = new ArrayList<>(expected), a = new ArrayList<>(actual);
        Collections.sort(e); Collections.sort(a);
        assertEquals(e, a);
    }

    /** Same ints, any order. */
    public static void sameInts(int[] expected, int[] actual) {
        int[] e = expected.clone(), a = actual.clone();
        Arrays.sort(e); Arrays.sort(a);
        assertEquals(Arrays.toString(e), Arrays.toString(a));
    }

    /** Same int[] rows, any row order. */
    public static void samePairs(int[][] expected, List<int[]> actual) {
        List<String> e = new ArrayList<>(), a = new ArrayList<>();
        for (int[] r : expected) e.add(Arrays.toString(r));
        for (int[] r : actual) a.add(Arrays.toString(r));
        Collections.sort(e); Collections.sort(a);
        assertEquals(e, a);
    }

    private static List<List<Integer>> sortOuter(List<List<Integer>> rows) {
        List<List<Integer>> c = new ArrayList<>(rows);
        c.sort((x, y) -> {
            for (int i = 0; i < Math.min(x.size(), y.size()); i++) {
                int d = Integer.compare(x.get(i), y.get(i));
                if (d != 0) return d;
            }
            return Integer.compare(x.size(), y.size());
        });
        return c;
    }
}
