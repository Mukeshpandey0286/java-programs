package BinaryTree.BinarySearchTree.Implementation;

public class Main {
    public static void main(String[] args) {
        BST tree =  new BST();
        int nums[] = {6,4,21,3,4,66,75,44,0};
        tree.populate(nums);
        tree.display();
        System.out.println(tree.isBalanced());
    }
}
