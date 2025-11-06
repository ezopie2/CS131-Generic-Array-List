public class FirstList<E> {
    private E[] ar;
    private int currentItem;

    @SuppressWarnings("unchecked")
    public FirstList() {
        ar = (E[]) new Object[10];
        currentItem = -1;
    }

    @SuppressWarnings("unchecked")
    public void doubleListSize() {
        E[] temp = (E[]) new Object[ar.length * 2];
        for (int i = 0; i <= currentItem; i++) temp[i] = ar[i];
        ar = temp;
    }

    public void addItem(E item) {
        if (currentItem == ar.length - 1) doubleListSize();
        ar[++currentItem] = item;
    }

    public void addItem(E item, int index) {
        if (currentItem == ar.length - 1) doubleListSize();
        for (int i = currentItem; i >= index; i--) ar[i + 1] = ar[i];
        ar[index] = item;
        currentItem++;
    }

    public void deleteItem(int index) {
        for (int i = index; i < currentItem; i++) ar[i] = ar[i + 1];
        ar[currentItem--] = null;
    }

    public int getLength() {
        return currentItem + 1;
    }

    public E getItem(int index) {
        return ar[index];
    }
}

