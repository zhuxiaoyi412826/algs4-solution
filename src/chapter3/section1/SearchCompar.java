package chapter3.section1;
/**
 * 单词频次统计方法
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class FrequencyResult {
    public final String key;
    public final int count;
    
    public FrequencyResult(String key, int count) {
        this.key = key;
        this.count = count;
    }
}

public class SearchCompar {
    private static final String FILE_PATH = "d:\\1\\algs4-java\\src\\chapter3\\section1\\cheshi.txt";
    
    public static FrequencyResult FrequencyCounter(int targetLength) {
        Map<String, Integer> symbolTable = new HashMap<>();
        
        try (Scanner scanner = new Scanner(new File(FILE_PATH))) {
            while (scanner.hasNext()) {
                String word = scanner.next().replaceAll("[^a-zA-Z]", "");
                if (word.length() == targetLength) {
                    symbolTable.put(word, symbolTable.getOrDefault(word, 0) + 1);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("文件未找到: " + FILE_PATH);
            return null;
        }
        
        String maxKey = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : symbolTable.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxKey = entry.getKey();
            }
        }
        
        return new FrequencyResult(maxKey, maxCount);
    }
    
    public static void main(String[] args) {
        int targetLength = 5;
        FrequencyResult result = FrequencyCounter(targetLength);
        
        if (result != null) {
            System.out.println("出现次数最多的键: " + result.key);
            System.out.println("出现次数: " + result.count);
        }
    }
}