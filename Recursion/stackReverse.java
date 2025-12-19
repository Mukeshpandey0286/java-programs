package Recursion;
import java.util.*;
public class stackReverse {
    //Stack<Integer>
    public static void  rever(Stack<Integer> st,  int arr[], int i, int last){
          if(st.size() ==0){
            return;
          }

          int elem = st.pop();
          arr[i] = elem;
          rever(st, arr, i+1, last-1);
          st.push(arr[last]);
          
          
        }
         
    public static void main(String[] args) {
      Stack<Integer> st=new Stack<>();
      st.push(1) ; 
      st.push(2) ; 
      st.push(3) ; 
      st.push(4) ; 
      st.push(5) ; 
      int arr[] = new int[st.size()];
    rever(st, arr, 0,st.size()-1);
      System.out.println(st);
    }
}
