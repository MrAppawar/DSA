import java.util.ArrayList;

public class TreeNode {

    private String data;
    private ArrayList<TreeNode> childrens;

    public TreeNode(String data){
        this.data = data;
        this.childrens = new ArrayList<>();
    }

    public ArrayList<TreeNode> addChild(TreeNode childNode){
        this.childrens.add(childNode);
        return childrens;
    }

    public String printTree(int level){
        String result;
        result = " ".repeat(level)+data+"\n";
        for(TreeNode node:this.childrens){
            result += node.printTree(level + 1);
        }
        return result;
    }

    //Binary Tree is a dataStructure in which every node have max two children
    // Binary Trees is family of all data Structure like( avl tree, heap tree , syntax tress , binary search tree, red-black tree
    // why? - huffman coding problem, heap priority problem, expresion parsing problem can be solved efficiently
    // types 1-full binary tree, 2-perfect binary tree, 3-complete binary tree, 4-balanced binary tree

    //treversal Binary Search Tree
    public void preOrder(TreeNode root){
        if (root == null) {
            return;
        }
        System.out.print(root.data+" ");
        ArrayList<TreeNode> child = root.childrens;
//        preOrder(root.childrens.get(0));
//        preOrder(root.childrens.get(1));
        for(TreeNode node:child){
            preOrder(node);
        }
    }

    public static void main(String[] args) {
        TreeNode drinks = new TreeNode("Drinks");
        TreeNode hot = new TreeNode("Hot");
        TreeNode cold = new TreeNode("Cold");
        drinks.addChild(hot);
        drinks.addChild(cold);
        TreeNode coffee = new TreeNode("Coffee");
        TreeNode tea = new TreeNode("Tea");
        hot.addChild(tea);
        hot.addChild(coffee);
        TreeNode beer = new TreeNode("Beer");
        TreeNode sprite = new TreeNode("Sprite");
        cold.addChild(beer);
        cold.addChild(sprite);
        System.out.println(drinks.printTree(0));
        drinks.preOrder(drinks);
    }
}
