package HashMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class stringFreq {
    public static void main(String[] args) {
        String s = "To Be Or Not To Be Or";
        HashMap<String, Integer> mp = new HashMap<>();

        String regex = "\\s+";
        String arr[] = s.split(regex);

        for(String str : arr){
            mp.put(str, mp.getOrDefault(str, 0)+1);
        }
        System.out.println(mp);
    }
}

