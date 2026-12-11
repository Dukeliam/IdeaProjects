public class MyArrayList {

    private int numberOfElements;
    private int[] elements = new int[10];

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public void add(int element) {
        elements[numberOfElements] = element;
        numberOfElements++;
    }

    public int size() {
        return numberOfElements;
    }

    public int get(int index) {
        if (index < 0 || index >= numberOfElements) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        return elements[index];
    }

    public void set(int index, int element) {
        if (index < 0 || index >= numberOfElements) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        elements[index] = element;
    }

    public int remove(int index) {
        if (index < 0 || index >= numberOfElements) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        int removedElement = elements[index];
        for (int count = index; count < numberOfElements - 1; count++) {
            elements[count] = elements[count + 1];
        }

        numberOfElements--;
        return removedElement;
    }

    public boolean contains(int element) {
        for (int index = 0; index < numberOfElements; index++) {
            if (elements[index] == element) {
                return true;
            }
        }

        return false;
    }

    public int indexOf(int element) {
        for (int index = 0; index < numberOfElements; index++) {
            if (elements[index] == element) {
                return index;
            }
        }

        return -1;
    }

    public int lastIndexOf(int element) {
        for (int index = numberOfElements - 1; index >= 0; index--) {
            if (elements[index] == element) {
                return index;
            }
        }

        return -1;
    }

    public void clear() {
        numberOfElements = 0;
    }
}
