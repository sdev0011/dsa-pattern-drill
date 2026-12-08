package drill.p05_intervals.s2_sweep;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MyCalendarIIITest {
    @Test void example() {
        MyCalendarIII c = new MyCalendarIII();
        assertEquals(1, c.book(10, 20));
        assertEquals(1, c.book(50, 60));
        assertEquals(2, c.book(10, 40));
        assertEquals(3, c.book(5, 15));
        assertEquals(3, c.book(5, 10));
        assertEquals(3, c.book(25, 55));
    }
    @Test void halfOpenTouchDoesNotStack() {
        MyCalendarIII c = new MyCalendarIII();
        assertEquals(1, c.book(1, 2));
        assertEquals(1, c.book(2, 3));
        assertEquals(2, c.book(1, 3));
    }
}
