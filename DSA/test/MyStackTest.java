import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyStackTest {

    MyStack stack;

    @BeforeEach
    void setUp() {
        stack = new MyStack(6);
    }

    @Test
    public void testThatStackIsEmpty() {
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testThatStackIsNotEmpty() {
        stack.push(10);

        assertFalse(stack.isEmpty());
    }

    @Test
    public void testThatSizeReturnsNumberOfElements() {
        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(3, stack.size());
    }

    @Test
    public void testThatPeekReturnsTopElement() {
        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(30, stack.peek());
    }

    @Test
    public void testThatPopReturnsAndRemovesTopElement() {
        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(30, stack.pop());
        assertEquals(2, stack.size());
    }

    @Test
    public void testThatPopThrowsExceptionWhenStackIsEmpty() {
        try {
            stack.pop();
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertEquals("Stack is empty", e.getMessage());
        }
    }

    @Test
    public void testThatPeekThrowsExceptionWhenStackIsEmpty() {
        try {
            stack.peek();
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertEquals("Stack is empty", e.getMessage());
        }
    }

    @Test
    public void testThatSearchReturnsPositionOfElement() {
        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(2, stack.search(20));
    }

    @Test
    public void testThatSearchReturnsMinusOneWhenElementDoesNotExist() {
        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(-1, stack.search(50));
    }

    @Test
    public void testThatPushAddsElementToStack() {
        stack.push(40);

        assertEquals(1, stack.size());
        assertEquals(40, stack.peek());
    }

    @Test
    public void testThatPushThrowsExceptionWhenStackIsFull() {
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(60);

        try {
            stack.push(70);
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertEquals("Stack is full", e.getMessage());
        }
    }

    @Test
    public void testThatStackBecomesEmptyAfterPop() {
        stack.push(10);

        stack.pop();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    public void testThatStackFollowsLIFO() {
        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(30, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
    }

    @Test
    public void testThatPeekDoesNotRemoveElement() {
        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.peek();

        assertEquals(3, stack.size());
        assertEquals(30, stack.peek());
    }

    @Test
    public void testThatSearchReturnsPositionOfNearestDuplicateElement() {
        stack.push(10);
        stack.push(20);
        stack.push(10);

        assertEquals(1, stack.search(10));
    }
}