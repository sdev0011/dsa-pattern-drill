package drill.p10_graphs.s3_uf;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class AccountsMergeTest {
    private static void same(List<List<String>> expected, List<List<String>> actual) {
        List<String> e = new ArrayList<>(), a = new ArrayList<>();
        for (List<String> r : expected) e.add(String.join(",", r));
        for (List<String> r : actual) a.add(String.join(",", r));
        Collections.sort(e); Collections.sort(a);
        assertEquals(e, a);
    }
    @Test void example() {
        same(List.of(List.of("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"), List.of("Mary", "mary@mail.com"), List.of("John", "johnnybravo@mail.com")),
            new AccountsMerge().accountsMerge(List.of(List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"), List.of("John", "johnsmith@mail.com", "john00@mail.com"), List.of("Mary", "mary@mail.com"), List.of("John", "johnnybravo@mail.com"))));
    }
    @Test void transitiveChain() {
        same(List.of(List.of("A", "a@x", "b@x", "c@x")),
            new AccountsMerge().accountsMerge(List.of(List.of("A", "a@x", "b@x"), List.of("A", "c@x"), List.of("A", "b@x", "c@x"))));
    }
}
