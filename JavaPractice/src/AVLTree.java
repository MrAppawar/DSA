public class AVLTree {
    public class Node{
        private int val;
        private Node left;
        private Node right;
        private int height;

        public Node(int val){
            this.val = val;
        }
        public int getValue(){
            return val;
        }
    }

    private BinarySearchTree.Node root;
    public AVLTree(){

    }

    public int getHeight(Node node){
        if(node == null){
            return 0;
        }
        return node.height;
    }
    public void insert(Node node, int data){
        this.insertHelper(node,data);
    }

    private Node insertHelper(Node node, int data) {
        if(node == null){
            node = new Node(data);
            node.height = 1;
            return node;
        }else if(node.val > data){
            node.left = insertHelper(node.left,data);
        }else{
            node.right = insertHelper(node.right,data);
        }
        node.height = 1 + Math.max(getHeight(node.left) , getHeight(node.left));
        int balance = getBalance(node);
        //left left
        if(balance > 1 && data < node.left.val){
            return rotateRight(node);
        }
        //left-right
        if(balance > 1 && data > node.left.val){
            node.left = rotateLeft(node);
            return rotateRight(node);
        }
        //right-left
        if(balance < -1 && data < node.right.val){
            rotateRight(node);
            return rotateLeft(node);
        }
        //right- right
        if(balance < -1 && data > node.left.val){
            return rotateLeft(node);
        }

        return node;
    }

    private Node rotateRight(Node disBalancednode){
        Node newNode = disBalancednode.left;
        disBalancednode.left = disBalancednode.left.right;
        newNode.right = disBalancednode;
        disBalancednode.height = 1 + Math.max(getHeight(disBalancednode.left),getHeight(disBalancednode.right));
        newNode.height = 1 + Math.max(getHeight(newNode.left),getHeight(newNode.right));
        return newNode;
    }

    private Node rotateLeft(Node disBalancednode){
        Node newNode = disBalancednode.right;
        disBalancednode.right = disBalancednode.right.left;
        newNode.left = disBalancednode;
        disBalancednode.height = 1 + Math.max(getHeight(disBalancednode.left),getHeight(disBalancednode.right));
        newNode.height = 1 + Math.max(getHeight(newNode.left),getHeight(newNode.right));
        return newNode;
    }

    private int getBalance(Node node){
        if(node == null){
            return 0;
        }
        return getHeight(node.left) - getHeight(node.right);
    }
}
