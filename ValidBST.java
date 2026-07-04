public class ValidBST {
    static class Node{
        int data;
        Node left, right;
        Node(int data){
            this.data = data;
        }
    }
    static boolean validBST(Node root){
        return validateBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    static boolean validateBST(Node node,  long min, long max){
        if (node == null) return true;
        if (node.data <= min || node.data >= max) return true;
        return validateBST(node.left, min, node.data) && validateBST(node.right, node.data, max);
    }
    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(7);
        root.right = new Node(15);
        root.right.left = new Node(7);
        root.right.left = new Node(11);
        root.right.right = new Node(15);
        System.out.println("BST valid: " + validBST(root));
        root.left.right = new Node(24);
        System.out.println("After update BST valid: " + validBST(root));
    }
}
