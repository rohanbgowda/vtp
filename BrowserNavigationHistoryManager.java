public class BrowserNavigationHistoryManager {
    private class Node {
        String url;
        Node next, prev;

        public Node(String url) {
            this.url = url;
        }

    }

    private Node head;
    private Node curr;
    private int size;
    private final int capacity;

    public BrowserNavigationHistoryManager(String homepage, int capacity) {
        this.head = new Node(homepage);
        this.curr = this.head;
        this.capacity = capacity;
        this.size = 1;
    }

    public void visit(String url) {
        Node newNode = new Node(url);
        curr.next = newNode;
        newNode.prev = curr;
        curr = newNode;
        size++;
        if (size > capacity) {
            head = head.next;
            head.prev = null;
            size--;
        }
    }

    public String back(int steps) {
        while (curr.prev != null && steps > 0) {
            curr = curr.prev;
            steps--;
        }
        return curr.url;
    }

    public String forward(int steps) {
        while (curr.next != null && steps > 0) {
            curr = curr.next;
            steps--;
        }
        return curr.url;
    }

    public static void main(String[] args){           
            BrowserNavigationHistoryManager browser = new BrowserNavigationHistoryManager("sjbbit.edu.in", 5);
            browser.visit("google.com");
            browser.visit("youtube.com");
            System.out.println("Current:" + browser.back(1));
            System.out.println("Current:" + browser.back(1));
            browser.visit("facebook.com");
            browser.visit("twitter.com");
        }
}
