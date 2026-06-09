package chapter2.section1;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.Random;
// 排序算法性能测试（不同数据类型元素）
class Exercise38_SortPerformanceTest {
    private static final int ARRAY_SIZE = 1000000; // 测试数组大小，可调整

    public static void main(String[] args) {
        System.out.println("=== 排序算法性能测试（不同数据类型元素）===");

        // 测试1：StringKeyElement
        System.out.println("\n1. 测试 StringKeyElement（主键String，附带double）");
        StringKeyElement[] arr1 = StringKeyElement.generateArray(ARRAY_SIZE); //  生成StringKeyElement类型的测试数组
        long time1 = measureSortTime(arr1);
        System.out.printf("排序耗时：%d ms%n", time1);

        // 测试2：DoubleKeyElement
        System.out.println("\n2. 测试 DoubleKeyElement（主键double，附带10个String）");
        DoubleKeyElement[] arr2 = DoubleKeyElement.generateArray(ARRAY_SIZE); //  生成DoubleKeyElement类型的测试数组
        long time2 = measureSortTime(arr2);
        System.out.printf("排序耗时：%d ms%n", time2);

        // 测试3：IntKeyElement
        System.out.println("\n3. 测试 IntKeyElement（主键int，附带int[20]）");
        IntKeyElement[] arr3 = IntKeyElement.generateArray(ARRAY_SIZE); //  生成IntKeyElement类型的测试数组
        long time3 = measureSortTime(arr3);
        System.out.printf("排序耗时：%d ms%n", time3);

        // 性能对比分析
        System.out.println("\n=== 性能对比分析 ===");
        System.out.println("耗时从低到高：");
        if (time3 < time2 && time2 < time1) {
            System.out.println("IntKeyElement < DoubleKeyElement < StringKeyElement");
        } else if (time3 < time1 && time1 < time2) {
            System.out.println("IntKeyElement < StringKeyElement < DoubleKeyElement");
        } else {
            System.out.println("不同环境下结果略有差异，但总体趋势：int主键最快，String主键最慢");
        }
    }

    // 通用排序时间测量方法
    private static <T extends Comparable<T>> long measureSortTime(T[] arr) {
        // 复制数组，避免影响后续测试
        T[] copy = Arrays.copyOf(arr, arr.length);
        long start = System.nanoTime();
        Arrays.sort(copy); // 使用Java内置的TimSort/双轴快排
        long end = System.nanoTime();
        return TimeUnit.NANOSECONDS.toMillis(end - start); //  转换为毫秒
    }
    
}



// 1. 主键为String类型的元素
class StringKeyElement implements Comparable<StringKeyElement> {
    private final String key;
    private final double value;

    /**
     * 构造方法：用于创建StringKeyElement类的实例对象
     * @param key 字符串类型的键值
     * @param value double类型的数值
     */
    public StringKeyElement(String key, double value) {
        this.key = key;    // 将传入的key参数赋值给对象的key属性
        this.value = value;    // 将传入的value参数赋值给对象的value属性
    }
// 法是我重写（覆盖）父类 / 接口里已有的方法
    @Override
    public int compareTo(StringKeyElement o) {
        return this.key.compareTo(o.key);
    }

/**
 * 生成指定大小的StringKeyElement数组
 * @param size 要生成的数组大小
 * @return 包含随机StringKeyElement元素的数组
 */
    public static StringKeyElement[] generateArray(int size) {
    // 创建随机数生成器实例
        Random rand = new Random(); //  创建随机数生成器
    // 创建指定大小的StringKeyElement数组
        StringKeyElement[] arr = new StringKeyElement[size];
    // 遍历数组，为每个元素生成随机值
        for (int i = 0; i < size; i++) {
            // 生成至少10个字符的随机字符串，格式为"Key_"加上8位数字
            String key = "Key_" + String.format("%08d", rand.nextInt(100000000));
        // 生成0到1之间的随机双精度浮点数
            double value = rand.nextDouble();
        // 创建StringKeyElement对象并赋值给数组当前元素
            arr[i] = new StringKeyElement(key, value);
        }
    // 返回生成的数组
        return arr;
    }
}

// 2. 主键为double类型的元素
class DoubleKeyElement implements Comparable<DoubleKeyElement> {
    private final double key;
    private final String[] strings = new String[10];

    public DoubleKeyElement(double key, Random rand) {
        this.key = key;
        // 生成10个长度≥10的字符串
        for (int i = 0; i < 10; i++) {
            strings[i] = "Str_" + String.format("%08d", rand.nextInt(100000000));
        }
    }

    @Override
    public int compareTo(DoubleKeyElement o) {
        return Double.compare(this.key, o.key);
    }

    public static DoubleKeyElement[] generateArray(int size) {
        Random rand = new Random();
        DoubleKeyElement[] arr = new DoubleKeyElement[size];
        for (int i = 0; i < size; i++) {
            double key = rand.nextDouble() * 1000000;
            arr[i] = new DoubleKeyElement(key, rand);
        }
        return arr;
    }
}

// 3. 主键为int类型的元素
class IntKeyElement implements Comparable<IntKeyElement> {
    private final int key;
    private final int[] values = new int[20];

    public IntKeyElement(int key, Random rand) {
        this.key = key;
        // 填充20个随机int值
        for (int i = 0; i < 20; i++) {
            values[i] = rand.nextInt();
        }
    }

    @Override
    public int compareTo(IntKeyElement o) {
        return Integer.compare(this.key, o.key);
    }

    public static IntKeyElement[] generateArray(int size) {
        Random rand = new Random();
        IntKeyElement[] arr = new IntKeyElement[size];
        for (int i = 0; i < size; i++) {
            int key = rand.nextInt();
            arr[i] = new IntKeyElement(key, rand);
        }
        return arr;
    }
}
