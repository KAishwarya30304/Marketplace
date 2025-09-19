import java.util.Queue;
import java.util.ArrayDeque;

public class queue {
    public static void main(String[] args) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        System.out.println("Queue: " + queue);
        System.out.println("peek: " + queue.peek());

        queue.poll();
        System.out.println("Queue after poll: " + queue);
    }
}
