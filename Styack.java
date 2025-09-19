import java.util.Stack;

    public class Styack {
        public static void main(String[] args) {
            Stack<Integer> stack = new Stack<>();
            stack.push(10);
            stack.push(20);
            System.out.println("peek: " + stack.peek());
            System.out.println("pop: " + stack.pop());
            System.out.println("Stack after pop: " + stack);
        }
    }


