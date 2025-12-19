package BinaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
  
 class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }
 

public class levelOrderTraversal {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(23);
        root.right = new TreeNode(15);
        root.left.left = new TreeNode(42);
        root.left.right = new TreeNode(35);
        root.right.left = new TreeNode(28);
        root.right.right = new TreeNode(7);

        System.out.println(bfs(root));
    }

    public static List<List<Integer>> bfs(TreeNode root){
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            int levelSize = q.size();
            List<Integer> currentLevel = new ArrayList<>(levelSize);

            for(int i=0; i<levelSize; i++){
                TreeNode curr = q.poll();
                currentLevel.add(curr.val);

                if (curr.left != null) {
                    q.offer(curr.left);
                }

                if (curr.right != null) {
                    q.offer(curr.right);
                }
            }
            ans.add(currentLevel);
        }
        return ans;
    }
}
