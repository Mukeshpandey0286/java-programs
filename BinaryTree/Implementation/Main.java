package BinaryTree.Implementation;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
       Scanner sc = new Scanner(System.in);
       bt.insert(sc);
    //    bt.display();
    bt.prettyDisplay();
    }
}
