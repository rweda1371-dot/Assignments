package assignment_2;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

public class Assignment2_Questions {

    // Q1
    public static String reverseStringUsingStack(String str) {
        if (str == null) return null;

        Stack<Character> stack = new Stack<>();
        for (char ch : str.toCharArray()) {
            stack.push(ch);
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    // Q2
    public static Stack<Integer> sortStack(Stack<Integer> input) {
        Stack<Integer> tempStack = new Stack<>();

        while (!input.isEmpty()) {
            int current = input.pop();
            while (!tempStack.isEmpty() && tempStack.peek() > current) {
                input.push(tempStack.pop());
            }
            tempStack.push(current);
        }
        return tempStack;
    }

    // Q3
    public static <T> void reverseQueue(Queue<T> queue) {
        if (queue == null || queue.isEmpty()) return;

        Stack<T> stack = new Stack<>();
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
    }

    // Q4
    static class MinPriorityQueue {
        private final PriorityQueue<Integer> pq = new PriorityQueue<>();

        public void enqueue(int value) {
            pq.offer(value);
        }

        public Integer dequeue() {
            return pq.poll();
        }
    }

    // Q5
    public static Queue<Integer> mergeSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> result = new LinkedList<>();

        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                result.offer(q1.poll());
            } else {
                result.offer(q2.poll());
            }
        }

        while (!q1.isEmpty()) result.offer(q1.poll());
        while (!q2.isEmpty()) result.offer(q2.poll());

        return result;
    }

    public static void main(String[] args) {
        // اختبار Q1
        System.out.println("Q1: " + reverseStringUsingStack("hello"));

        Stack<Integer> s = new Stack<>();
        s.push(30);
        s.push(10);
        s.push(50);
        s.push(20);
        System.out.println("Q2: " + sortStack(s));

        Queue<Integer> q = new LinkedList<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        reverseQueue(q);
        System.out.println("Q3: " + q);

        MinPriorityQueue pq = new MinPriorityQueue();
        pq.enqueue(40);
        pq.enqueue(10);
        pq.enqueue(25);
        System.out.println("Q4: " + pq.dequeue() + ", " + pq.dequeue() + ", " + pq.dequeue());

        Queue<Integer> q1 = new LinkedList<>();
        q1.offer(1);
        q1.offer(5);
        q1.offer(9);

        Queue<Integer> q2 = new LinkedList<>();
        q2.offer(2);
        q2.offer(3);
        q2.offer(10);

        System.out.println("Q5: " + mergeSortedQueues(q1, q2));
    }
}