import java.util.NoSuchElementException;

public class MyQueue {

    private int numberOfElements;
    private Integer[] elements;

    public MyQueue(int capacity) {
        elements = new Integer[capacity];
    }

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public boolean offer(int element) {
        if (numberOfElements == elements.length) {
            return false;
        }

        elements[numberOfElements] = element;
        numberOfElements++;

        return true;
    }

    public int size() {
        return numberOfElements;
    }

    public Integer peek() {
        if (isEmpty()) {
            return null;
        }

        return elements[0];
    }

    public Integer poll() {
        if (isEmpty()) {
            return null;
        }

        int removedElement = elements[0];

        for (int index = 0; index < numberOfElements - 1; index++) {
            elements[index] = elements[index + 1];
        }

        numberOfElements--;

        return removedElement;
    }

    public int remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        int removedElement = elements[0];

        for (int index = 0; index < numberOfElements - 1; index++) {
            elements[index] = elements[index

                    + 1



                    ];
        }

        numberOfElements--;
        return removedElement;
    }

    public int element() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        return elements[0];
    }



}