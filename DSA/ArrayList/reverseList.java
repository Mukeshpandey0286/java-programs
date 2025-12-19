package DSA.ArrayList;

import java.util.ArrayList;

// we have to reverse an arrayList

public class reverseList {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<>();

        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);
        l.add(6);
        l.add(7);
        l.add(8);
        l.add(9);
        l.add(10);
        System.out.println(" Original ArrayList :-");
        System.out.println(l);
        reverseArrayList(l);
        System.out.println("Reverse ArrayList :-");
        System.out.println(l);
        
    }

    public static void reverseArrayList(ArrayList<Integer> l){
        int i=0, j = l.size() -1;

        while (i < j) {
            Integer temp = l.get(i);
            l.set(i , l.get(j));
            l.set(j, temp);
            i++;
            j--;
        }
    }
}
