package dsa;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyTreeMapTest {
    MyTreeMap<Integer, Integer> myTreeMap;

    @BeforeAll
    static void initAll() {

    }

    @BeforeEach
    void init() {
        myTreeMap = new MyTreeMap<>();
    }

    @Test
    void test() {
        assertTrue(true, "Not true");
    }

    @Test
    void testFirstAndLastKey() {
        MyTreeMap<Integer, Integer> map = new MyTreeMap<>();
        assertNull(map.firstKey());
        assertNull(map.lastKey());
        map.put(1, 1);
        assertEquals(1, map.firstKey());
        assertEquals(1, map.lastKey());
        for (int i = 2; i <= 7; i++) {
            map.put(i, i);
        }
        assertEquals(1, map.firstKey());
        assertEquals(7, map.lastKey());
    }

    @Test
    void testRemoveNodeWithTwoChildrenReturnsItsValue() {
        MyTreeMap<Integer, String> map = new MyTreeMap<>();
        map.put(2, "two");
        map.put(1, "one");
        map.put(3, "three");
        assertEquals("two", map.remove(2));
        assertEquals("{1=one, 3=three}", map.toString());
    }

    @AfterEach
    void tearDown() {

    }

    @AfterAll
    static void tearDownAll() {

    }
}
