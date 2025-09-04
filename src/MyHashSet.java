import java.util.Arrays;
import java.util.LinkedList;

public class MyHashSet<T> {
    private static final int DEFAULT_CAPACITY = 16;
    private final LinkedList<T>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashSet() {
        buckets = new LinkedList[DEFAULT_CAPACITY];
        for (int i = 0; i < DEFAULT_CAPACITY; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    public boolean add(T element) {
        if (contains(element)) return false;
        
        int bucketIndex = getBucketIndex(element);
        buckets[bucketIndex].add(element);
        size++;
        return true;
    }

    public boolean remove(T element) {
        int bucketIndex = getBucketIndex(element);
        boolean removed = buckets[bucketIndex].remove(element);
        if (removed) size--;
        return removed;
    }

    private int getBucketIndex(T element) {
        return Math.abs(element.hashCode()) % buckets.length;
    }

    public boolean contains(T element) {
        int bucketIndex = getBucketIndex(element);
        return buckets[bucketIndex].contains(element);
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        return Arrays.toString(buckets);
    }
}