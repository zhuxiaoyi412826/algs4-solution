package chapter3.section1;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class Exercise41 {
    
    private static final String FILE_PATH = "d:\\1\\algs4-java\\src\\chapter3\\section1\\cheshi.txt";
    
    /**
     * 向文件写入 N 个 32 位二进制整数
     * @param N 要生成的整数数量
     * @param filePath 文件路径
     */
    public static void writeBinaryIntegers(int N, String filePath) {
        Random random = new Random();
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            for (int i = 0; i < N; i++) {
                int num = random.nextInt();  // 生成随机整数（32位）
                // 转换为32位二进制字符串
                String binary = Integer.toBinaryString(num);
                // 补齐到32位（负数已经是32位，正数需要补前导0）
                while (binary.length() < 32) {
                    binary = "0" + binary;
                }
                writer.println(binary);
            }
            System.out.println("成功写入 " + N + " 个 32 位二进制整数到文件: " + filePath);
        } catch (IOException e) {
            System.out.println("写入文件失败: " + e.getMessage());
        }
    }
    
    /**
     * 向默认文件写入 N 个 32 位二进制整数
     * @param N 要生成的整数数量
     */
    public static void writeBinaryIntegers(int N) {
        writeBinaryIntegers(N, FILE_PATH);
    }
    
    /**
     * 从文件读取二进制字符串并转换为整数数组
     * @return 整数数组
     */
    public static Integer[] readBinaryIntegers() {
        try (Scanner scanner = new Scanner(new File(FILE_PATH))) {
            java.util.List<Integer> list = new java.util.ArrayList<>();
            while (scanner.hasNext()) {
                String binary = scanner.next();
                // 将32位二进制字符串转换为整数
                int num = (int) Long.parseLong(binary, 2);
                list.add(num);
            }
            return list.toArray(new Integer[0]);
        } catch (IOException e) {
            System.out.println("读取文件失败: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * 测试二分查找和插值查找的性能对比，返回速度倍数
     * @param N 数据量
     * @return 插值查找比二分查找快的倍数
     */
    public static double compareSearchPerformance(int N) {
        // 1. 生成数据
        writeBinaryIntegers(N);
        
        // 2. 读取数据
        Integer[] data = readBinaryIntegers();
        if (data == null || data.length == 0) {
            System.out.println("数据读取失败");
            return 0;
        }
        
        // 3. 构建两个符号表
        BinarySearchST<Integer, Integer> binaryST = new BinarySearchST<>(N);
        Exercise24_InterpolationSearchST<Integer, Integer> interpolationST = new Exercise24_InterpolationSearchST<>(N);
        
        // 插入所有数据
        for (int num : data) {
            binaryST.put(num, num);
            interpolationST.put(num, num);
        }
        
        // 4. 测试查找性能
        Random random = new Random();
        int searchCount = 1000;  // 查找次数
        
        // 二分查找测试
        long startTime1 = System.nanoTime();
        for (int i = 0; i < searchCount; i++) {
            int target = data[random.nextInt(data.length)];
            binaryST.get(target);
        }
        long endTime1 = System.nanoTime();
        long binaryTime = endTime1 - startTime1;
        
        // 插值查找测试
        long startTime2 = System.nanoTime();
        for (int i = 0; i < searchCount; i++) {
            int target = data[random.nextInt(data.length)];
            interpolationST.get(target);
        }
        long endTime2 = System.nanoTime();
        long interpolationTime = endTime2 - startTime2;
        
        // 5. 输出结果
        System.out.println("\n=== 查找性能对比 (N=" + N + ") ===");
        System.out.println("数据类型: 32位二进制整数");
        System.out.println("查找次数: " + searchCount);
        System.out.println("二分查找耗时: " + binaryTime / 1_000_000.0 + " ms");
        System.out.println("插值查找耗时: " + interpolationTime / 1_000_000.0 + " ms");
        
        double ratio = (double) binaryTime / interpolationTime;
        System.out.println("插值查找速度是二分查找的 " + String.format("%.2f", ratio) + " 倍");
        
        return ratio;
    }
    
    public static void main(String[] args) {
        System.out.println("=== 32位二进制整数查找性能测试 ===");
        System.out.println("从 N=1 开始递增，寻找达到 1倍、2倍、10倍速度提升的 N 值");
        
        boolean found1x = false;
        boolean found2x = false;
        boolean found10x = false;
        
        int N = 1;
        
        while (!found10x) {
            double ratio = compareSearchPerformance(N);
            
            // 检查是否达到目标倍数
            if (!found1x && ratio >= 1.0) {
                System.out.println("\n*** 达到 1 倍速度提升！N = " + N + " ***");
                found1x = true;
            }
            
            if (!found2x && ratio >= 2.0) {
                System.out.println("\n*** 达到 2 倍速度提升！N = " + N + " ***");
                found2x = true;
            }
            
            if (ratio >= 10.0) {
                System.out.println("\n*** 达到 10 倍速度提升！N = " + N + " ***");
                found10x = true;
                System.out.println("\n=== 测试结束 ===");
                System.out.println("插值查找在 N=" + N + " 时比二分查找快 10 倍以上");
                break;
            }
            
            // 递增 N 值
            if (N < 100) {
                N += 10;
            } else if (N < 1000) {
                N += 100;
            } else if (N < 10000) {
                N += 1000;
            } else {
                N += 5000;
            }
        }
    }
}