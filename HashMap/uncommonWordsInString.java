package HashMap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class uncommonWordsInString {

    public static void main(String[] args) {

        String s1 = "this apple is sweet";
        String s2 = "this apple is sour";
       HashMap<String, Integer> wordCount = new HashMap<>();
        
        String regex = "[,\\.\\s]";
          String[] arr1 = s1.split(regex);
          String[] arr2 = s2.split(regex);
        for(String s: arr1){
            wordCount.put(s, wordCount.getOrDefault(s, 0)+1);
        }

        for(String s: arr2){
            wordCount.put(s, wordCount.getOrDefault(s, 0)+1); 
        }
        List<String> uncommonWords = new ArrayList<>();
        
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() == 1) {
                uncommonWords.add(entry.getKey());
            }
        }
        
        System.out.println(Arrays.toString(uncommonWords.toArray(new String[0])));
        
    }

}
