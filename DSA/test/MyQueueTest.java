import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class MyQueueTest {

    MyQueue queue;

    @BeforeEach
    void setUp() {
        queue = new MyQueue(6);
    }

    @Test
    public void testThatQueueIsNotEmpty() {
        queue.offer(10);

        assertFalse(queue.isEmpty());
    }

    @Test
    public void testThatSizeReturnsNumberOfElements() {
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        assertEquals(3, queue.size());
    }

    @Test
    public void testThatPeekReturnsFirstElement() {
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        assertEquals(10, queue.peek());
    }

    @Test
    public void testThatPeekDoesNotRemoveElement() {
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        queue.peek();

        assertEquals(3, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    public void testThatPollReturnsAndRemovesFirstElement() {
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        assertEquals(10, queue.poll());
        assertEquals(2, queue.size());
        assertEquals(20, queue.peek());
    }

    @Test
    public void testThatPollReturnsNullWhenQueueIsEmpty() {
        assertNull(queue.poll());
    }

    @Test
    public void testThatRemoveReturnsAndRemovesFirstElement() {
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        assertEquals(10, queue.remove());
        assertEquals(2, queue.size());
        assertEquals(20, queue.peek());
    }

    @Test
    public void testThatRemoveThrowsExceptionWhenQueueIsEmpty() {
        try {
            queue.remove();
            fail("Expected NoSuchElementException");
        } catch (NoSuchElementException e) {

        }
    }

    @Test
    public void testThatElementReturnsFirstElement() {
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        assertEquals(10, queue.element());
    }

    @Test
    public void testThatElementThrowsExceptionWhenQueueIsEmpty() {
        try {
            queue.element();
            fail("Expected NoSuchElementException");
        } catch (NoSuchElementException e) {

        }
    }

    @Test
    public void testThatOfferReturnsFalseWhenQueueIsFull() {
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);
        queue.offer(60);

        assertFalse(queue.offer(70));
        assertEquals(6, queue.size());
    }

}