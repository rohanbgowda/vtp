import java.util.PriorityQueue;

public class CustomerSupportTicketScheduler {
    static class Ticket{
        int priority, timestamp;
        String id;
        Ticket (int priority, int timestamp, String id){
            this.priority = priority;
            this.timestamp = timestamp;
            this.id = id;
        }
        @Override
        public String toString(){
            return String.format("[id: %-5s | priority: %d | time: %d]", id, priority, timestamp);
        }
    }
    static PriorityQueue<Ticket> ticketQueue = new PriorityQueue<>((a, b) -> a.priority != b.priority
            ? Integer.compare(b.priority, a.priority)
            : Integer.compare(a.timestamp, b.timestamp));
    public static void main(String[] args){
        addTicket("T01", 1, 100);
        addTicket("T02", 6, 110);
        addTicket("T03", 4, 80);
        addTicket("T04", 4, 120);
        addTicket("T05", 5, 102);
        addTicket("T06", 6, 101);
        System.out.println("**** Processing Ticket *****");
        while (!ticketQueue.isEmpty()) {
            System.out.println("Processing: " + ticketQueue.poll());
        }
    }
    private static void addTicket(String id, int priority, int timestamp){
        Ticket t = new Ticket(priority, timestamp, id);
        ticketQueue.offer(t);
        System.out.println("Received: " + t);
    }
}

