package Recursion;

import java.util.ArrayList;
import java.util.List;

public class leetcode241 {
    public static void main(String[] args) {
        String s = "2-3+4-1*6";
        List<Integer> sol = diffWaysToCompute(s);
        System.out.println(sol);
        
    }
    public static List<Integer> diffWaysToCompute(String s) {
        List<Integer> ans = new ArrayList<>();

        // iterate over the full string 
        for(int i=0; i<s.length(); i++){
            char curr = s.charAt(i);

            // if in the curr character we find any operator then break them from the operator int two parts 
            if(curr == '+' || curr == '-' || curr == '*'){
                // in one part we call for left substring 
                String left = s.substring(0, i);
                // in another part we call for left right part 
                String right = s.substring(i+1);

                // this will compute for both 
                List<Integer> leftAns = diffWaysToCompute(left);
                List<Integer> rightAns = diffWaysToCompute(right);

                // if any operator is there solve that accordingly 
                for(int x : leftAns){
                    for(int y : rightAns){
                        if(curr == '+'){
                            ans.add(x+y);
                        }else if(curr == '-'){
                            ans.add(x-y);
                        }else{
                            ans.add(x*y);
                        }
                    }
                }
            }
        }
        // if in the whole string there is no operator add full string to ans
        if(ans.size() == 0) ans.add(Integer.parseInt(s));
        return ans;
    }

}
