package chapter3.section1;

import java.util.HashMap;
import java.util.Map;

public class a {
    public static void main(String[] args) {
        // 简单符号表测试用例
        // 输入: S E A R C H E X A M P L E (对应值 0-12)
        Map<String, Integer> st = new HashMap<String, Integer>();
        
        String[] keys = {"S", "E", "A", "R", "C", "H", "E", "X", "A", "M", "P", "L", "E"};
        
        System.out.println("=== 符号表测试 ===");
        System.out.println("输入数据: S E A R C H E X A M P L E (值 0-12)");
        System.out.println();
        
        // 插入数据
        for (int i = 0; i < keys.length; i++) {
            st.put(keys[i], i);
            System.out.println("put(\"" + keys[i] + "\", " + i + ")");
        }
        
        System.out.println();
        System.out.println("=== 符号表内容 ===");
        // 遍历输出
        for (Map.Entry<String, Integer> entry : st.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        
        System.out.println();
        System.out.println("=== 查询测试 ===");
        System.out.println("get(\"A\") = " + st.get("A"));
        System.out.println("get(\"E\") = " + st.get("E"));
        System.out.println("get(\"Z\") = " + st.get("Z"));  // 不存在的键
        System.out.println("contains(\"M\") = " + st.containsKey("M"));
        System.out.println("size() = " + st.size());
    }
}
