import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BinaryTreeLL {
    //Binary Tree is a dataStructure in which every node have max two children
    // Binary Trees is family of all data Structure like( avl tree, heap tree , syntax tress , binary search tree, red-black tree
    // why? - huffman coding problem, heap priority problem, expresion parsing problem can be solved efficiently
    // types 1-full binary tree, 2-perfect binary tree, 3-complete binary tree, 4-balanced binary tree

    private BinaryNode root;

    //treversal Binary Search Tree
    // time complexity = O(n)<, space complexity = O(n)
    public void preOrder(BinaryNode root){
        if (root == null) {
            return;
        }
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }

    //inorder traveesal
    // time complexity = O(n)<, space complexity = O(n)
    public void inOrder(BinaryNode root){
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    //postorder traveesal
    // time complexity = O(n)<, space complexity = O(n)
    public void postOrder(BinaryNode root){
        if (root == null) {
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+" ");
    }

    //level Order
    public void levelOrder(BinaryNode root){
        Queue<BinaryNode> queue = new LinkedList<BinaryNode>();
        queue.add(root);
        while(!queue.isEmpty()){
            BinaryNode currentOne = queue.remove();
            System.out.print(currentOne.data+" ");
            if(currentOne.left != null){
                queue.add(currentOne.left);
            }
            if(currentOne.right != null){
                queue.add(currentOne.right);
            }
        }
    }

    //search operation in Binary tree
    public void search(String ip){
        Queue<BinaryNode> queue = new LinkedList<BinaryNode>();
        queue.add(root);
        while(!queue.isEmpty()){
            BinaryNode current = queue.remove();
            if(current.data == ip){
                System.out.println("value found !!");
                return;
            }else{
                if(current.left != null){
                    queue.add(current.left);
                }
                if(current.right != null){
                    queue.add(current.right);
                }
            }
        }
        System.out.println("value Not found !!");
    }

    // inserting node in Binary tree
    // time complexity = O(n)<, space complexity = O(n)
    public void insert(String input){
        BinaryNode newNode = new BinaryNode(input);
        if (root == null) {
           root = newNode;
           System.out.println("Inserted!! ");
           return;
        } else {
            Queue<BinaryNode> queue = new LinkedList<BinaryNode>();
            queue.add(root);
            while(!queue.isEmpty()){
                BinaryNode currentOne = queue.remove();
                if(currentOne.left == null){
                    currentOne.left = newNode;
                    System.out.println("Inserted!! ");
                    break;
                }
                else if(currentOne.right == null){
                    currentOne.right = newNode;
                    System.out.println("Inserted!! ");
                    break;
                }
                else{
                    queue.add(currentOne.left);
                    queue.add(currentOne.right);
                }
            }
        }
    }

    public void delete(){
//  udemy
    }

    // inorder traversal by using iterative approach
    public void inOrderTraversal(BinaryNode root) {
        Stack<BinaryNode> stack = new Stack<>();
        BinaryNode current = root;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            System.out.print(current.data + " ");
            current = current.right;
        }
    }

    public void preOrderTraversal(BinaryNode root) {
        Stack<BinaryNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            BinaryNode node = stack.pop();
            System.out.print(node.data+" ");
            if(node.right != null){
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }
    }

    public void postOrderTraversal(BinaryNode root) {
        Stack<BinaryNode> stack = new Stack<>();
        Stack<BinaryNode> stack1 = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            BinaryNode node = stack.pop();
            stack1.push(node);
            if (node.left != null) {
                stack.push(node.left);
            }
            if(node.right != null){
                stack.push(node.right);
            }
        }
        while (!stack1.isEmpty()) {
            BinaryNode node = stack1.pop();
            System.out.print(node.data+" ");
        }
    }

    static class BinaryNode {
        private String data;
        private BinaryNode left;
        private BinaryNode right;

        public BinaryNode(String data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {

        BinaryTreeLL bt = new BinaryTreeLL();
        BinaryNode n1 = new BinaryNode("N1");
        BinaryNode n2 = new BinaryNode("N2");
        BinaryNode n3 = new BinaryNode("N3");
        BinaryNode n4 = new BinaryNode("N4");
        BinaryNode n5 = new BinaryNode("N5");
        BinaryNode n6 = new BinaryNode("N6");
        BinaryNode n7 = new BinaryNode("N7");
        BinaryNode n8 = new BinaryNode("N8");
        BinaryNode n9 = new BinaryNode("N9");
        bt.root = n1;
        n1.left = n2;
        n1.right = n3;
        n2.left = n4;
        n2.right = n5;
        n4.left = n6;
        n4.right = n7;
        n3.left = n8;
        n3.right = n9;

//        bt.preOrder(bt.root);
//        System.out.println();
//        bt.inOrder(bt.root);
        System.out.println();
        bt.postOrder(bt.root);
//        System.out.println();
//        bt.levelOrder(bt.root);
//        System.out.println();
//        bt.search("N5");
//        bt.insert("N10");
//        System.out.println();
//        bt.levelOrder(bt.root);

//        bt.inOrderTraversal(bt.root);
//        bt.preOrderTraversal(bt.root);
        System.out.println();
          bt.postOrderTraversal(bt.root);



    }
}
