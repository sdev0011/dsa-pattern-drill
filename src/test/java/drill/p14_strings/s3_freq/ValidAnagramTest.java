package drill.p14_strings.s3_freq;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ValidAnagramTest {
    @Test void yes() { assertTrue(new ValidAnagram().isAnagram("anagram", "nagaram")); }
    @Test void no() { assertFalse(new ValidAnagram().isAnagram("rat", "car")); }
    @Test void lengths() { assertFalse(new ValidAnagram().isAnagram("a", "ab")); }
    @Test void counts() { assertFalse(new ValidAnagram().isAnagram("aab", "abb")); }
}
