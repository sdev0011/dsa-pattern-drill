package drill.p11_backtracking.s3_prune;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class GenerateParenthesesTest {
    @Test void three() { Check.sameStrings(List.of("((()))", "(()())", "(())()", "()(())", "()()()"), new GenerateParentheses().generateParenthesis(3)); }
    @Test void one() { Check.sameStrings(List.of("()"), new GenerateParentheses().generateParenthesis(1)); }
    @Test void catalan() { assertEquals(14, new GenerateParentheses().generateParenthesis(4).size()); }
}
