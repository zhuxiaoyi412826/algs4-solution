package chapter2.section1;
// 书本上的练习题 
import java.util.Scanner;
import java.io.*;

import edu.princeton.cs.algs4.In;
public class demo2 {
    // 打印未排序数组
    // Comparable[]：可以是字符串数组、整数数组、Double 数组等所有能比较的数组
       private static void show1(Comparable[] a){
        System.out.println("未排序数组");
       for (int i = 0; i < a.length; i++){
           System.out.print(a[i]+" ");
       }
       System.out.println(); //  换行
   }
   // 选择排序
   public static void sort(Comparable[] a){

    int N = a.length;
    for (int i =0; i<N;i++){
        int min = i;
        for (int j = i+1; j<N;j++){
            if (less(a[j], a[min])) min = j;
            //  如果当前元素a[j]小于已知最小值a[min]，则更新最小值索引
        }
        exch(a, i, min); //  内层循环结束后 交换数组a中索引i和min位置的元素
    }
    }

// 插入排序 
 public static void sort1(Comparable[] a){
     int N = a.length;
     for (int i = 1; i < N; i++){
        for (int j = i; j > 0 && less(a[j], a[j-1]); j--){
            exch(a, j, j-1); //  将当前元素a[j]插入到已排序部分的正确位置
        }
 }


}

// 希尔排序
public static void sort2(Comparable[] a){
    int N = a.length;
    int h = 1;
    while (h < N/3) h = 3*h + 1; //  增量序列 //  使用Knuth提出的增量序列公式来生成初始增量h     该序列为1, 4, 13, 40, 121,...，即h = 3*h + 1
    while (h >= 1) { //  当增量h大于等于1时，进行希尔排序
        for (int i = h; i < N; i++) { //  对每个子数组进行插入排序         从第h个元素开始，逐个向后扫描
            for (int j = i; j >= h && less(a[j], a[j-h]); j -= h) { //  在子数组中进行插入排序             如果当前元素比它前面相隔h个位置的元素小，则交换它们             直到找到合适的位置，或者到达子数组的起始位置
                exch(a, j, j-h);
            }
    
    }   
        h /= 3;      // 减小增量，继续排序
    }










   }
   public static boolean less(Comparable v, Comparable w){
       return v.compareTo(w) < 0;
   }
   public static void exch(Comparable[] a, int i, int j){
       Comparable t = a[i];
       a[i] = a[j];
       a[j] = t;
   }
//    打印排序完数组a中的所有元素，每个元素占一行

      private static void show(Comparable[] a){
           System.out.println("已排序数组");
       for (int i = 0; i < a.length; i++){
           System.out.print(a[i] + " ");
       }
   }
//    判断数组是否排序完成 全部满足 → 返回 true（已排序） 有一个不满足 → 返回 false（未排序）
   public static boolean isSorted(Comparable[] a){
       for (int i = 1; i < a.length; i++){
           if (less(a[i], a[i-1])){
               return false;
           }
       }
       return true; //  遍历完成，说明数组已排序
   }
//    比较选择排序和插入排序和希尔排序 的效率
   public static void compareSortTimes(int size) {
       Integer[] arr1 = new Integer[size];
       Integer[] arr2 = new Integer[size];
       Integer[] arr3 = new Integer[size];
       for (int i = 0; i < size; i++) {
           arr1[i] = (int)(Math.random() * size * 10); //  为arr1数组的第i个元素赋值为0到size*10之间的随机整数
           arr2[i] = arr1[i];
           arr3[i] = arr1[i];
       }
       saveArrayToFile(arr1, "0.txt");


       long startTime = System.currentTimeMillis();
    //    sort(arr1);
    //    long selectionTime = System.currentTimeMillis() - startTime;
    //    saveArrayToFile(arr1, "1.txt");

//        startTime = System.currentTimeMillis();
//        sort1(arr2);
//        long insertionTime = System.currentTimeMillis() - startTime;
//   saveArrayToFile(arr2, "2.txt");

       startTime = System.currentTimeMillis();
       sort2(arr3);
       long shellSortTime = System.currentTimeMillis() - startTime;
       saveArrayToFile(arr3, "3.txt");


      System.out.println("\n--- 排序算法时间比较 ---");
       System.out.println("数组大小: " + size);
    //    System.out.println("选择排序耗时: " + selectionTime + " ms");
    //    System.out.println("插入排序耗时: " + insertionTime + " ms");
       System.out.println("希尔排序耗时: " + shellSortTime + " ms");
    //    System.out.println("选择排序更快: " + (selectionTime < insertionTime));
       System.out.println();
   }
//    将数组保存到文件中
   private static void saveArrayToFile(Comparable[] arr, String filename) {
       try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
           for (Comparable item : arr) {
               writer.print(item + " ");
           }
           System.out.println("数据已保存到文件: " + filename);
       } catch (IOException e) {
           System.out.println("保存文件 " + filename + " 失败: " + e.getMessage());
       }
   }
   public static void main(String[] args){
    // 需要导普林斯顿大学算法课 的工具库：algs4.jar
    //    String[] a = In.readStrings();
    // Scanner sc = new Scanner(System.in);
    //     String line = sc.nextLine();    // 读取一整行输入
    //     String[] a = line.split("\\s+"); // 按空格/多个空格切分成数组
    Integer[] a = {1,9,3,2,5,6,10,8,4,7};
    
    show1(a);
    //  选择排序
    //    sort(a);
    //  插入排序
    //    sort1(a);
    //  希尔排序
            // sort2(a);

            //   System.out.println("是否排序成功：" + isSorted(a));

       assert isSorted(a);
        show(a);
        
        // System.out.println("\n--- 排序算法时间比较 ---");
        // 测试不同数据下排序算法的性能
        // compareSortTimes(1000);
        // compareSortTimes(5000);
        // compareSortTimes(10000);
        // compareSortTimes(50000);
        compareSortTimes(1000000);
        

   }
    
}
