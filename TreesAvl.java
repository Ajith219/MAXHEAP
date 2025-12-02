class Node{
    int data;
    Node left, right;
    int height;
    Node (int data){
        this.data = data;
        left = right = null;
        height=1;
    }
}
class Tree{
    Node root;
    Tree(){
        this.root = null;
    }
    public void InOrder(Node node){
        if(node == null){
            return;
        }
        InOrder(node.left);
        System.out.print(node.data + " ");
        InOrder(node.right); 
    }
    public void PreOrder(Node node){
        if(node == null){
            return;
        }
        System.out.print(node.data + " ");
        PreOrder(node.left); 
        PreOrder(node.right); 
    }
    public void PostOrder(Node node){
        if(node == null){
            return;
        }
        PostOrder(node.left); 
        PostOrder(node.right); 
        System.out.print(node.data + " ");
    }
    /*public int FindHeight(Node node){
        if(node == null){
            return 0;
        }
        return 1 + Math.max(FindHeight(node.left), FindHeight(node.right)); 
    }*/
   int height(Node node) {
        if (node == null) return 0;
        return node.height;
    }

    int getBalance(Node node) {
        if (node == null) return 0;
        return height(node.left) - height(node.right);
    }

    // RIGHT ROTATION
    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));

        return x; 
    }
    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y; 
    }
}
public class TreesAVL{
    public static void main(String[] args) {
        Tree t = new Tree();
        t.root = new Node(1);
        t.root.left = new Node(2);
        t.root.right = new Node(3);
        t.root.left.left = new Node(4);
        t.root.left.right = new Node(5);
        t.root.right.left = new Node(6);
        t.root.right.right = new Node(7);
        System.out.println("Binary Tree:"+ t.root.data);
        System.out.println("InOrder Traversal:");
        t.InOrder(t.root);
        System.out.println("\nPreOrder Traversal:");
        t.PreOrder(t.root);
        System.out.println("\nPostOrder Traversal:");
        t.PostOrder(t.root);
        //System.out.println("\nHeight of the tree:"+ t.height(t.root));
        
    }
}