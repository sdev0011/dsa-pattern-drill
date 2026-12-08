package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CatalogTypeaheadTest {
    private static CatalogTypeahead sample() {
        CatalogTypeahead t = new CatalogTypeahead();
        t.insert("phone case", 50); t.insert("phone charger", 90); t.insert("photo frame", 90); t.insert("pen", 10); t.insert("laptop", 70);
        return t;
    }
    @Test void bySalesThenTitle() { assertEquals(List.of("phone charger", "photo frame", "phone case"), sample().suggest("ph", 10)); }
    @Test void truncatesToK() { assertEquals(List.of("phone charger", "photo frame"), sample().suggest("p", 2)); }
    @Test void emptyPrefixIsGlobal() { assertEquals(List.of("phone charger", "photo frame", "laptop"), sample().suggest("", 3)); }
    @Test void unknownPrefix() { assertEquals(List.of(), sample().suggest("x", 5)); }
    @Test void deepPrefix() { assertEquals(List.of("phone case"), sample().suggest("phone ca", 5)); }
    @Test void sharedPrefix() { assertEquals(List.of("phone charger", "phone case"), sample().suggest("phone c", 5)); }
    @Test void laterInsertUpdatesEveryNodeOnPath() { CatalogTypeahead t = sample(); t.insert("pencil", 1000); assertEquals(List.of("pencil", "pen"), t.suggest("pen", 5)); assertEquals("pencil", t.suggest("", 1).get(0)); }
}
