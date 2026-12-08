package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ValidPalindromeTest {
    @Test void sentence() { assertTrue(new ValidPalindrome().isPalindrome("A man, a plan, a canal: Panama")); }
    @Test void notPalindrome() { assertFalse(new ValidPalindrome().isPalindrome("race a car")); }
    @Test void onlySpaces() { assertTrue(new ValidPalindrome().isPalindrome(" ")); }
    @Test void digitsAreNotLetters() { assertFalse(new ValidPalindrome().isPalindrome("0P")); }
}
