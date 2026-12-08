package drill.p14_strings.s3_freq;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FirstUniqueCharacterTest {
    @Test void first() { assertEquals(0, new FirstUniqueCharacter().firstUniqChar("leetcode")); }
    @Test void later() { assertEquals(2, new FirstUniqueCharacter().firstUniqChar("loveleetcode")); }
    @Test void none() { assertEquals(-1, new FirstUniqueCharacter().firstUniqChar("aabb")); }
}
