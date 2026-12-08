package drill.p03_prefix.s3_diff;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CorporateFlightBookingsTest {
    @Test void example() { assertArrayEquals(new int[] {10, 55, 45, 25, 25}, new CorporateFlightBookings().corpFlightBookings(new int[][] {{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5)); }
    @Test void second() { assertArrayEquals(new int[] {10, 25}, new CorporateFlightBookings().corpFlightBookings(new int[][] {{1, 2, 10}, {2, 2, 15}}, 2)); }
}
