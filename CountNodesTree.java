public class CountNodesTree {
    static class Node{
        int value;
        Node left, right;
        Node(int val){
            this.value = val;
        }
    }
    static int countNode(Node root){
        if (root == null) return 0;
        return 1 + countNode(root.left) + countNode(root.right);
    }
    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(6);
        root.left.left = new Node(7);
        root.left.right = new Node(11);
        root.left.right = new Node(15);
        int res = countNode(root);
        System.out.println("Total number of nodes: " + res);
    }
}
