package drill.p01_two_pointers.s2_write;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MoveZeroesTest {
    @Test void example() { int[] a = {0, 1, 0, 3, 12}; new MoveZeroes().moveZeroes(a); assertArrayEquals(new int[] {1, 3, 12, 0, 0}, a); }
    @Test void single() { int[] a = {0}; new MoveZeroes().moveZeroes(a); assertArrayEquals(new int[] {0}, a); }
    @Test void noZeros() { int[] a = {1, 2}; new MoveZeroes().moveZeroes(a); assertArrayEquals(new int[] {1, 2}, a); }
    @Test void zerosFirst() { int[] a = {0, 0, 4, -1}; new MoveZeroes().moveZeroes(a); assertArrayEquals(new int[] {4, -1, 0, 0}, a); }
}
