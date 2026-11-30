package dsa;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyPriorityQueueTest {
    MyPriorityQueue<Integer> myPriorityQueue;

    @BeforeAll
    static void initAll() {

    }

    @BeforeEach
    void init() {
        myPriorityQueue = new MyPriorityQueue<>();
        myPriorityQueue.clear();
    }

    @Test
    void test() {
        assertTrue(true, "Not true");
    }

    @Test
    void testToArrayLengthIsSize() {
        MyPriorityQueue<Integer> queue = new MyPriorityQueue<>();
        queue.offer(3);
        queue.offer(1);
        assertEquals(2, queue.toArray().length);
    }

    @AfterEach
    void tearDown() {

    }

    @AfterAll
    static void tearDownAll() {

    }
}
