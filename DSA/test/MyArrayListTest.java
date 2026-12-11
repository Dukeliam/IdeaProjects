import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyArrayListTest {

    MyArrayList list;

    @BeforeEach
    void setUp() {
        list = new MyArrayList();
    }

    @Test
    public void testThatArrayListIsEmpty() {
        assertTrue(list.isEmpty());
    }

    @Test
    public void testThatArrayListIsNotEmpty() {
        list.add(10);

        assertFalse(list.isEmpty());
    }

    @Test
    public void testThatSizeReturnsNumberOfElements() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
    }

    @Test
    public void testThatGetReturnsElementAtSpecifiedIndex() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(20, list.get(1));
    }

    @Test
    public void testThatGetThrowsExceptionForInvalidIndex() {
        list.add(10);
        list.add(20);
        list.add(30);

        try {
            list.get(3);
            fail("Expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException e) {

        }
    }

    @Test
    public void testThatSetThrowsExceptionForInvalidIndex() {
        list.add(10);
        list.add(20);
        list.add(30);

        try {
            list.set(3, 50);
            fail("Expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException e) {

        }
    }

    @Test
    public void testThatRemoveDeletesElementAtSpecifiedIndex() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(20, list.remove(1));
        assertEquals(2, list.size());
        assertEquals(30, list.get(1));
    }

    @Test
    public void testThatRemoveThrowsExceptionForInvalidIndex() {
        list.add(10);
        list.add(20);
        list.add(30);

        try {
            list.remove(3);
            fail("Expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException e) {

        }
    }

    @Test
    public void testThatContainsReturnsTrueWhenElementExists() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.contains(20));
    }

    @Test
    public void testThatContainsReturnsFalseWhenElementDoesNotExist() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertFalse(list.contains(50));
    }

    @Test
    public void testThatIndexOfReturnsIndexOfElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(1, list.indexOf(20));
    }

    @Test
    public void testThatIndexOfReturnsFirstOccurrence() {
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);

        assertEquals(0, list.indexOf(10));
    }

    @Test
    public void testThatLastIndexOfReturnsLastOccurrence() {
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);

        assertEquals(2, list.lastIndexOf(10));
    }

    @Test
    public void testThatClearRemovesAllElements() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.clear();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }
}