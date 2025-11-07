package datastructures;


public class MyArray<T> {
    private T[] data;
    private int size;

    public MyArray() {
        data = (T[]) new Object[10];
        size = 0;
    }

    public void add(T value) {
        if (size == data.length) resize();
        data[size++] = value;
    }

    public T get(int index) {
        if (index >= size || index < 0) throw new IndexOutOfBoundsException();
        return data[index];
    }

    public int size() {
        return size;
    }

    private void resize() {
        T[] newData = (T[]) new Object[data.length * 2];
        System.arraycopy(data, 0, newData, 0, data.length);
        data = newData;
    }
}
