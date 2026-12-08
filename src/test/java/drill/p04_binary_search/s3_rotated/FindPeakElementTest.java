package drill.p04_binary_search.s3_rotated;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FindPeakElementTest {
    private static void assertPeak(int[] a, int i) {
        assertTrue(i >= 0 && i < a.length, "index out of range: " + i);
        assertTrue(i == 0 || a[i] > a[i - 1], "not greater than left neighbour at " + i);
        assertTrue(i == a.length - 1 || a[i] > a[i + 1], "not greater than right neighbour at " + i);
    }
    @Test void example() { int[] a = {1, 2, 3, 1}; assertPeak(a, new FindPeakElement().findPeakElement(a)); }
    @Test void twoPeaks() { int[] a = {1, 2, 1, 3, 5, 6, 4}; assertPeak(a, new FindPeakElement().findPeakElement(a)); }
    @Test void single() { int[] a = {1}; assertPeak(a, new FindPeakElement().findPeakElement(a)); }
    @Test void descending() { int[] a = {5, 4, 3, 2, 1}; assertPeak(a, new FindPeakElement().findPeakElement(a)); }
    @Test void ascending() { int[] a = {1, 2, 3, 4, 5}; assertPeak(a, new FindPeakElement().findPeakElement(a)); }
}
