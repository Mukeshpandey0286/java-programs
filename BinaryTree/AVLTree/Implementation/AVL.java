package BinaryTree.AVLTree.Implementation;

public class AVL {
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

    public int height() {
        return height(root);
      }
      
    private int height(Node node){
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
        return rotate(node);
    }

    public Node rotate(Node node){
        if (height(node.left) - height(node.right) > 1) {
            // left heavy
            if(height(node.left.left) - height(node.left.right) > 0) {
              // left left case
              return rightRotate(node);
            }
            if(height(node.left.left) - height(node.left.right) < 0) {
              // left right case
              node.left = leftRotate(node.left);
              return rightRotate(node);
            }
          }
      
          if (height(node.left) - height(node.right) < -1) {
            // right heavy
            if(height(node.right.left) - height(node.right.right) < 0) {
              // right right case
              return leftRotate(node);
            }
            if(height(node.right.left) - height(node.right.right) > 0) {
              // left right case
              node.right = rightRotate(node.right);
              return leftRotate(node);
            }
          }
      
          return node;
    }

    public Node rightRotate(Node p) {
        Node c = p.left;
        Node t = c.right;
    
        c.right = p;
        p.left = t;
        
        p.height = Math.max(height(p.left), height(p.right) + 1);
        c.height = Math.max(height(c.left), height(c.right) + 1);
    
        return c;
      }
    
      public Node leftRotate(Node c) {
        Node p = c.right;
        Node t = p.left;
    
        p.left = c;
        c.right = t;
        
        p.height = Math.max(height(p.left), height(p.right) + 1);
        c.height = Math.max(height(c.left), height(c.right) + 1);
    
        return p;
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
