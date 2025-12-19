package BinaryTree.SegmentTree.ques;

import java.util.Scanner;

public class arr_query_max_elem {
     static int arr[] = new int[100005];
     static int seg[];

    public static void main(String[] args) {
        int n = 7;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array elements:- ");

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        // Initialize the segment tree
        seg = new int[4 * n];
        build(0, 0, n - 1);
        
        int query = 4;
        while (query-- > 0) {
            int l, r;
            System.out.println("Enter l & r values :-");
            l = sc.nextInt();
            r = sc.nextInt();
            if (l < 0 || r >= n || l > r) {
                System.out.println("Invalid query range");
                continue;
            }

            System.out.println(query(0, 0, n-1, l, r));
        }
    }

       // Build the segment tree
    private static void build(int ind, int low, int high) {
        if (low == high) {
            seg[ind] = arr[low]; // Leaf node
            return;
        }

        int mid = (low + high) / 2;
        build(2 * ind + 1, low, mid);        // Build left subtree
        build(2 * ind + 2, mid + 1, high);  // Build right subtree
        seg[ind] = Math.max(seg[2 * ind + 1], seg[2 * ind + 2]); // Combine
    }


    // Query the segment tree for max in range [l, r]
    private static int query(int ind, int low, int high, int l, int r) {
        // Completely within range
        if (low >= l && high <= r) {
            return seg[ind];
        }

        // Completely out of range
        if (high < l || low > r) {
            return Integer.MIN_VALUE; // Neutral value for max operation
        }

        // Partially within range
        int mid = (low + high) / 2;
        int left = query(2 * ind + 1, low, mid, l, r);        // Left child
        int right = query(2 * ind + 2, mid + 1, high, l, r);  // Right child

        // Combine only if valid values are returned
    if (left == Integer.MIN_VALUE) return right;
    if (right == Integer.MIN_VALUE) return left;
        return Math.max(left, right); 
    }
}
