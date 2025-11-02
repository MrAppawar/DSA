class BinarySearchTree {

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

    private Node root;
    public BinarySearchTree(){

    }

    public int height(Node node){
        if(node == null){
            return -1;
        }
        return node.height;
    }

    public boolean isEmpty(){
        return root == null;
    }
    public void display(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.getValue()+" ");
        display(root.left);
        display(root.right);
    }

    //insert node in bst by iterartive
    public void insert(int data){
        Node newNode = new Node(data);
        Node current = root;
        if(isEmpty()){
            root = newNode;
            return;
        }else{
            while(current !=null){
                if(current.getValue()>data){
                    if(current.left == null){
                        current.left = newNode;
                        break;
                    }
                    current = current.left;
                }else{
                    if(current.right == null){
                        current.right = newNode;
                        break;
                    }
                    current = current.right;
                }
            }
        }
    }

    //insert node in bst by recursive
    public void insertrecursive(int value){
        root = insertrec(root,value);
    }

    private Node insertrec(Node node,int data){
        if(node == null){
            node = new Node(data);
            return node;
        }
        if(data < node.val){
             node.left = insertrec(node.left,data);
        }
        if(data > node.val){
             node.right = insertrec(node.right,data);
        }
        node.height = Math.max(height(node.left),height(node.right)) + 1;
        return node;
    }

    public void populate(int[] arr){
        for(Integer i : arr){
            insertrecursive(i);
        }
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(10);
        bst.insert(15);
        bst.insert(5);
        bst.insert(2);
//        bst.insertrecursive(25);

        bst.display(bst.root);
        System.out.println();
        BinarySearchTree bst1 = new BinarySearchTree();
        bst1.populate(new int[] {5,2,7,4,1,8,9,6});
        bst.display(bst1.root);

    }
}

