package dsa;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyTreeSetTest {
    MyTreeSet<Integer> myTreeSet;

    @BeforeAll
    static void initAll() {

    }

    @BeforeEach
    void init() {
        myTreeSet = new MyTreeSet<>();
        myTreeSet.clear();
    }

    @Test
    void test() {
        assertTrue(true, "Not true");
    }

    @Test
    void testEquals() {
        MyTreeSet<Integer> a = new MyTreeSet<>();
        MyTreeSet<Integer> b = new MyTreeSet<>();
        a.add(1);
        a.add(2);
        b.add(2);
        b.add(1);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        b.add(3);
        assertNotEquals(a, b);
    }

    @AfterEach
    void tearDown() {

    }

    @AfterAll
    static void tearDownAll() {

    }
}
