import java.util.Arrays;

public class MyStack {

    private int numberOfElement;
    private int[] elements;

    public MyStack(int stackSize) {
        elements = new int[stackSize];
    }

    public boolean isEmpty() {
        return numberOfElement == 0;
    }

    public int size() {
        return numberOfElement;
    }

    public void push(int element) {
        if (numberOfElement == elements.length) {
            throw new IllegalStateException("Stack is full");
        }
        elements[numberOfElement] = element;
        numberOfElement++;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return elements[numberOfElement - 1];
    }


    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        int removedElement = elements[numberOfElement - 1];
        numberOfElement--;
        return removedElement;
    }

    public int search(int element) {
        for (int index = numberOfElement - 1; index >= 0; index--) {
            if (elements[index] == element) {
                return numberOfElement - index;
            }
        }

        return -1;
    }

}
