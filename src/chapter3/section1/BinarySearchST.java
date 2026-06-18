package chapter3.section1;
/**
 * 有序数组二分查找
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class BinarySearchST<Key extends Comparable<Key>, Value> {
    private Key[] keys;
    private Value[] vals;
    private int N;

    public BinarySearchST(int capacity) {
        keys = (Key[]) new Comparable[capacity];
        vals = (Value[]) new Object[capacity];
    }

    public int size() {
        return N;
    }

    public boolean isEmpty() {
        return N == 0;
    }

    public Value get(Key key) {
        if (isEmpty()) return null;
        int i = rank(key);
        if (i < N && keys[i].compareTo(key) == 0) return vals[i];
        else return null;
    }

    public int rank(Key key) {
        int lo = 0, hi = N - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = key.compareTo(keys[mid]);
            if (cmp < 0) hi = mid - 1;
            else if (cmp > 0) lo = mid + 1;
            else return mid;
        }
        return lo;
    }

    public void put(Key key, Value val) {
        int i = rank(key);
        if (i < N && keys[i].compareTo(key) == 0) {
            vals[i] = val;
            return;
        }
        for (int j = N; j > i; j--) {
            keys[j] = keys[j - 1];
            vals[j] = vals[j - 1];
        }
        keys[i] = key;
        vals[i] = val;
        N++;
    }

    public Key min() {
        return keys[0];
    }

    public Key max() {
        return keys[N - 1];
    }

    public Key select(int k) {
        return keys[k];
    }

    public Iterable<Key> keys() {
        return keys(min(), max());
    }

    public Iterable<Key> keys(Key lo, Key hi) {
        Queue<Key> queue = new Queue<>();
        if (lo.compareTo(hi) > 0) return queue;
        for (int i = rank(lo); i < rank(hi); i++)
            queue.enqueue(keys[i]);
        if (contains(hi)) queue.enqueue(keys[rank(hi)]);
        return queue;
    }

    public boolean contains(Key key) {
        return get(key) != null;
    }

    private static final String FILE_PATH = "d:\\1\\algs4-java\\src\\chapter3\\section1\\cheshi.txt";

    public static FrequencyResult BinarySearchST(int targetLength) {
        BinarySearchST<String, Integer> st = new BinarySearchST<>(10000);
        
        try (Scanner scanner = new Scanner(new File(FILE_PATH))) {
            while (scanner.hasNext()) {
                String word = scanner.next().replaceAll("[^a-zA-Z]", "");
                if (word.length() == targetLength) {
                    Integer count = st.get(word);
                    if (count == null) st.put(word, 1);
                    else st.put(word, count + 1);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("文件未找到: " + FILE_PATH);
            return null;
        }
        
        String maxKey = null;
        int maxCount = 0;
        for (String key : st.keys()) {
            int count = st.get(key);
            if (count > maxCount) {
                maxCount = count;
                maxKey = key;
            }
        }
        
        return new FrequencyResult(maxKey, maxCount);
    }

    public static void main(String[] args) {
        int targetLength = 5;
        FrequencyResult result = BinarySearchST(targetLength);
        
        if (result != null) {
            System.out.println("出现次数最多的键: " + result.key);
            System.out.println("出现次数: " + result.count);
        }
    }
}

class Queue<Item> implements Iterable<Item> {
    private Node first, last;
    private int n;
    
    private class Node {
        Item item;
        Node next;
    }
    
    public boolean isEmpty() { return first == null; }
    public int size() { return n; }
    
    public void enqueue(Item item) {
        Node oldlast = last;
        last = new Node();
        last.item = item;
        last.next = null;
        if (isEmpty()) first = last;
        else oldlast.next = last;
        n++;
    }
    
    public Item dequeue() {
        Item item = first.item;
        first = first.next;
        if (isEmpty()) last = null;
        n--;
        return item;
    }
    
    public java.util.Iterator<Item> iterator() {
        return new ListIterator();
    }
    
    private class ListIterator implements java.util.Iterator<Item> {
        private Node current = first;
        
        public boolean hasNext() { return current != null; }
        public Item next() {
            Item item = current.item;
            current = current.next;
            return item;
        }
    }
}
