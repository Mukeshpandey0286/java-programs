package Searching.LinearSearch;

public class linearSearch {
    public static void main(String[] args) {
        int arr[] = {22,3,4,43,32,48,90};
        int target = 32;

        for(int i=0; i<arr.length; i++){
            if (arr[i] == target) {
                System.out.println("target is in index :- " + i);
                break;
            }
        }
        System.out.println("target is not found in the given array!!");
    }
}
