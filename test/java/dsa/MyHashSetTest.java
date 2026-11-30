package dsa;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyHashSetTest {
    MyHashSet<Integer> myHashSet;

    @BeforeAll
    static void initAll() {

    }

    @BeforeEach
    void init() {
        myHashSet = new MyHashSet<>();
        myHashSet.clear();
    }

    @Test
    void test() {
        assertTrue(true, "Not true");
    }

    @Test
    void testEqualsAndHashCodeIgnoreCapacity() {
        MyHashSet<Integer> a = new MyHashSet<>();
        MyHashSet<Integer> b = new MyHashSet<>(4);
        for (int i = 1; i <= 50; i++) {
            a.add(i);
            b.add(51 - i);
        }
        assertEquals(50, a.size());
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        b.remove(7);
        assertNotEquals(a, b);
    }

    @AfterEach
    void tearDown() {

    }

    @AfterAll
    static void tearDownAll() {

    }
}
