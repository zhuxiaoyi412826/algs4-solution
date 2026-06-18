package chapter3.section1;
/**
 * 插值法查找
 */
public class Exercise24_InterpolationSearchST<Key extends Comparable<Key>, Value> {
    private Key[] keys;// 是一个存储 Key 类型元素的数组
    private Value[] vals;
    private int N;

    public Exercise24_InterpolationSearchST(int capacity) {
        keys = (Key[]) new Comparable[capacity]; 
        //  创建一个可比较类型的Key数组，并将其赋值给keys变量 数组大小为capacity，通过强制类型转换将Object数组转换为Comparable数组
        vals = (Value[]) new Object[capacity];
    }

    public int size() {
        return N;
    }

    public boolean isEmpty() {
        return N == 0;
    }

    /**
     * 向有序符号表中插入键值对
     * @param key 要插入的键
     * @param val 要插入的值
     */
    public void put(Key key, Value val) {
        int lo = 0, hi = N - 1;
        while (lo <= hi) {
            int pos = interpolatePos(lo, hi, key);
            pos = Math.max(lo, Math.min(pos, hi));
            int cmp = key.compareTo(keys[pos]);
            if (cmp == 0) {
                vals[pos] = val;
                return;
            } else if (cmp < 0) hi = pos - 1;
            else lo = pos + 1;
        }
        for (int i = N; i > lo; i--) {
            keys[i] = keys[i - 1];
            vals[i] = vals[i - 1];
        }
        keys[lo] = key;
        vals[lo] = val;
        N++;
    }

    private int interpolatePos(int lo, int hi, Key key) {
        if (!(keys[lo] instanceof Integer && keys[hi] instanceof Integer))
            return (lo + hi) / 2;
        int kx = (Integer) key; //  将key和keys数组中的lo、hi位置的元素都转换为int类型
        int klo = (Integer) keys[lo];
        int khi = (Integer) keys[hi];
        if (khi == klo) return lo;
        return lo + (kx - klo) * (hi - lo) / (khi - klo);
         //  使用插值算法计算并返回最可能的索引位置         这种方法基于假设键值在数组中是均匀分布的
    }

    public Value get(Key key) {
        int lo = 0, hi = N - 1;
        while (lo <= hi) {
            int pos = interpolatePos(lo, hi, key);
            pos = Math.max(lo, Math.min(pos, hi));
            int cmp = key.compareTo(keys[pos]);
            if (cmp == 0) return vals[pos];
            else if (cmp < 0) hi = pos - 1;
            else lo = pos + 1;
        }
        return null;
    }

    public static void main(String[] args) {
        Exercise24_InterpolationSearchST<Integer, Integer> st = new Exercise24_InterpolationSearchST<>(20);
        int[] arr = {10,20,30,40,50,60,70,80,90};
        for (int num : arr) st.put(num, num);
        // System.out.println(st.get(30));
        // System.out.println(st.get(90));
        
        System.out.println("\n=== 调用 FrequencyCounter 方法 ===");
        long startTime1 = System.currentTimeMillis();
        FrequencyResult result = SearchCompar.FrequencyCounter(5);
        long endTime1 = System.currentTimeMillis();
        if (result != null) {
            System.out.println("出现次数最多的键: " + result.key);
            System.out.println("出现次数: " + result.count);
        }
        System.out.println("耗时: " + (endTime1 - startTime1) + " ms");
        
        System.out.println("\n=== 调用 BinarySearchST 统计方法 ===");
        int targetLength = 5;
        long startTime2 = System.currentTimeMillis();
        FrequencyResult bstResult = BinarySearchST.BinarySearchST(targetLength);
        long endTime2 = System.currentTimeMillis();
        if (bstResult != null) {
            System.out.println("字符串长度: " + targetLength);
            System.out.println("出现次数最多的键: " + bstResult.key);
            System.out.println("出现次数: " + bstResult.count);
        }
        System.out.println("耗时: " + (endTime2 - startTime2) + " ms");
    }
}
