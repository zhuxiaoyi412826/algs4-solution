package chapter1.section1;

import java.util.Scanner;
import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        
        // 1. 定义一个 3行4列 的原始数组（m=3, n=4）
        int[][] arr = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        // 2. 获取行数 m 和列数 n
        int m = arr.length;      // 行数：3
        int n = arr[0].length;   // 列数：4

        // 3. 创建转置数组：n行m列
        int[][] transpose = new int[n][m];

        // 4. 核心：遍历原数组，赋值给转置数组
        for (int i = 0; i < m; i++) {       // 遍历原数组 行
            for (int j = 0; j < n; j++) {   // 遍历原数组 列
                transpose[j][i] = arr[i][j]; // 交换行列
            }
        }

        // -------------------打印原数组-------------------
        System.out.println("原数组：");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + "\t"); // \t = 制表符，对齐
            }
            System.out.println();
        }

        // -------------------打印转置后的数组-------------------
        System.out.println("\n转置后的数组：");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(transpose[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
