import java.util.Vector;

public class GenericContainer<T> {
    private Vector<T> items;

    public GenericContainer() {
        this.items = new Vector<>();
    }

    public GenericContainer(int initialCapacity) {
        this.items = new Vector<>(initialCapacity);
    }

    public void add(T item) {
        if (item != null) {
            items.add(item);
        }
    }

    public T get(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        return items.get(index);
    }

    public boolean remove(T item) {
        return items.remove(item);
    }

    public int size() {
        return items.size();
    }

    public Vector<T> getAll() {
        Vector<T> copy = new Vector<>();
        copy.addAll(items);
        return copy;
    }

    public void clear() {
        items.clear();
    }

    public boolean contains(T item) {
        return items.contains(item);
    }

    public void addAll(Vector<T> other) {
        if (other != null) {
            items.addAll(other);
        }
    }

    @Override
    public String toString() {
        return "GenericContainer{" + items + "}";
    }
}