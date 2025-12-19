package BinaryTree.BinarySearchTree.Implementation;

public class BST {
    public class Node{
        private int value;
        private Node left;
        private Node right;
        private int height;

        public Node(int val){
            this.value = val;
        }
        public int getValue(){
            return value;
        }
    }

    private Node root;

    public int height(Node node){
        if (node == null) {
            return -1;
        }
        return node.height;
    }

    public boolean isEmpty(Node node){
        return node == null;
    }

    public void insert(int val){
       root = insert(val, root);
    }
    private Node insert(int val, Node node){
        if (node == null) {
            node = new Node(val);
            return node;
        }

        if (val < node.value) {
            node.left = insert(val, node.left);
        }
        if (val > node.value) {
            node.right = insert(val, node.right);
        }

        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }

    public boolean isBalanced(){
        return balanced(root);
    }
    private boolean balanced(Node node){
        if (node == null) {
            return true;
        }
        return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
    }

    public void populate(int[] nums){
        for(int i : nums){
            insert(i);
        }
    }

    public void display(){
        display(root, "Root Node :- ");
    }
    private void display(Node node, String details){
        if (node == null) {
            return;
        }
        System.out.println(details+ node.value);

        display(node.left, "Left child of " + node.value + " is :- ");
        display(node.right, "Right child of " + node.value + " is :- ");
    }
}
