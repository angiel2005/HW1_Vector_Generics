import java.util.Vector;

public class VectorUtils {

    public static <T> void swap(Vector<T> vec, int index1, int index2) {
        if (vec == null) {
            throw new IllegalArgumentException("Vector cannot be null");
        }

        if (index1 < 0 || index1 >= vec.size() || index2 < 0 || index2 >= vec.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        T temp = vec.get(index1);
        vec.set(index1, vec.get(index2));
        vec.set(index2, temp);
    }

    public static <T extends Comparable<T>> T findMax(Vector<T> vec) {
        if (vec == null || vec.isEmpty()) {
            throw new IllegalArgumentException("Vector cannot be null or empty");
        }

        T max = vec.get(0);
        for (int i = 1; i < vec.size(); i++) {
            T current = vec.get(i);
            if (current.compareTo(max) > 0) {
                max = current;
            }
        }
        return max;
    }

    public static <T> int countMatches(Vector<T> vec, T target) {
        if (vec == null) {
            return 0;
        }

        int count = 0;
        for (T element : vec) {
            if (target == null ? element == null : target.equals(element)) {
                count++;
            }
        }
        return count;
    }

    @FunctionalInterface
    public interface Predicate<T> {
        boolean test(T t);
    }

    public static <T> Vector<T> filter(Vector<T> vec, Predicate<T> condition) {
        if (vec == null) {
            return new Vector<>();
        }

        Vector<T> result = new Vector<>();
        for (T element : vec) {
            if (condition.test(element)) {
                result.add(element);
            }
        }
        return result;
    }

    public static Vector<Product> filterProducts(Vector<Product> vec, String category) {
        return filter(vec, product -> category.equals(product.getCategory()));
    }

    public static <T extends Number> double sumNumbers(Vector<T> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        for (T number : numbers) {
            sum += number.doubleValue();
        }
        return sum;
    }

    public static <T extends Number> double averageNumbers(Vector<T> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0.0;
        }

        return sumNumbers(numbers) / numbers.size();
    }
}