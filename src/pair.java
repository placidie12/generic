import java.util.Objects;

public class pair<K, V> {
    private final K key;
    private final V value;


    public pair(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null!");
        }
        this.key = key;
        this.value = value;
    }


    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }


    @Override
    public String toString() {
        return String.format("(Key: %s, Value: %s)", key, value);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        pair<?, ?> pair = (pair<?, ?>) o;
        return Objects.equals(key, pair.key) && Objects.equals(value, pair.value);
    }


    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }


    public static <K, V> pair<K, V> create(K key, V value) {
        return new pair<>(key, value);
    }
}
