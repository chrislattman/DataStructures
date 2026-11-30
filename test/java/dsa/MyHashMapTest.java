package dsa;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyHashMapTest {
    MyHashMap<Integer, Integer> myHashMap;

    @BeforeAll
    static void initAll() {

    }

    @BeforeEach
    void init() {
        myHashMap = new MyHashMap<>();
        myHashMap.clear();
    }

    @Test
    void test() {
        assertTrue(true, "Not true");
    }

    @Test
    void testResizeKeepsAllEntries() {
        for (int i = 1; i <= 200; i++) {
            myHashMap.put(i, i * 10);
        }
        assertEquals(200, myHashMap.size());
        for (int i = 1; i <= 200; i++) {
            assertEquals(i * 10, myHashMap.get(i));
        }
    }

    @Test
    void testNegativeAndOverflowingHashes() {
        // "polygenelubricants".hashCode() == Integer.MIN_VALUE
        MyHashMap<String, Integer> strings = new MyHashMap<>(10);
        strings.put("polygenelubricants", 1);
        assertEquals(1, strings.get("polygenelubricants"));
        // Second key collides with the first; probing past it overflows int
        MyHashMap<Integer, Integer> ints = new MyHashMap<>(10);
        ints.put(Integer.MAX_VALUE - 10, 1);
        ints.put(Integer.MAX_VALUE, 2);
        assertEquals(2, ints.get(Integer.MAX_VALUE));
    }

    @Test
    void testRemovedEntriesAreNotValues() {
        myHashMap.put(1, 100);
        myHashMap.remove(1);
        assertFalse(myHashMap.containsValue(100));
        assertEquals(0, myHashMap.values().size());
    }

    @Test
    void testEqualsAndHashCodeIgnoreCapacity() {
        MyHashMap<Integer, Integer> other = new MyHashMap<>(4);
        myHashMap.put(1, 1);
        myHashMap.put(5, 5);
        other.put(5, 5);
        other.put(1, 1);
        assertEquals(myHashMap, other);
        assertEquals(myHashMap.hashCode(), other.hashCode());
        other.put(1, 2);
        assertNotEquals(myHashMap, other);
    }

    @AfterEach
    void tearDown() {

    }

    @AfterAll
    static void tearDownAll() {

    }
}
