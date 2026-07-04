import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
public class PrintNodeBFS {
    static class Node {
        int val;
        Node left, right;
        Node(int v) {
            this.val = v;
        }
    }

    public static int count(Node root) {
        if (root == null) {
            return 0;
        }
        return 1 + count(root.left) + count(root.right);
    }

    static List<List<Integer>> printNodeBFS(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null)
            return res;
        Queue<Node> que = new LinkedList<>();
        que.offer(root);
        while (!que.isEmpty()) {
            int size = que.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Node node = que.poll();
                level.add(node.val);
                if (node.left != null)
                    que.offer(node.left);
                if (node.right != null)
                    que.offer(node.right);
            }
            res.add(level);
        }
        return res;
    }

    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(6);
        root.left.left = new Node(7);
        root.left.right = new Node(11);
        root.left.right = new Node(15);
        System.out.println(count(root));
        System.out.println(printNodeBFS(root));
    }
}
