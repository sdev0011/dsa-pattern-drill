package drill.p14_strings.s2_hash;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RepeatedDNASequencesTest {
    @Test void example() { Check.sameStrings(List.of("AAAAACCCCC", "CCCCCAAAAA"), new RepeatedDNASequences().findRepeatedDnaSequences("AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT")); }
    @Test void overlapping() { Check.sameStrings(List.of("AAAAAAAAAA"), new RepeatedDNASequences().findRepeatedDnaSequences("AAAAAAAAAAAAA")); }
    @Test void tooShort() { Check.sameStrings(List.of(), new RepeatedDNASequences().findRepeatedDnaSequences("ACGT")); }
}
