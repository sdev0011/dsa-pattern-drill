package drill.p03_prefix.s3_diff;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MaximumPopulationYearTest {
    @Test void example() { assertEquals(1993, new MaximumPopulationYear().maximumPopulation(new int[][] {{1993, 1999}, {2000, 2010}})); }
    @Test void deathYearDoesNotCount() { assertEquals(1960, new MaximumPopulationYear().maximumPopulation(new int[][] {{1950, 1961}, {1960, 1971}, {1970, 1981}})); }
    @Test void single() { assertEquals(1950, new MaximumPopulationYear().maximumPopulation(new int[][] {{1950, 1951}})); }
    @Test void lateOverlap() { assertEquals(2040, new MaximumPopulationYear().maximumPopulation(new int[][] {{2000, 2045}, {2040, 2050}, {1990, 2041}})); }
}
