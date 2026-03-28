
public class Main {
    public static void main(String[] args) {

        // Stack test
        ArrayStack stack = new ArrayStack(5);
        stack.push(10);
        stack.push(20);
        System.out.println("Stack Pop: " + stack.pop());

        System.out.println("Reverse: " + StackApplications.reverse("Hello"));
        System.out.println("Balanced: " + StackApplications.isBalanced("(())"));

        // Queue test
        ArrayQueue queue = new ArrayQueue(5);
        queue.enqueue(1);
        queue.enqueue(2);
        System.out.println("Queue Dequeue: " + queue.dequeue());

        ApplicationsQueue.printerQueue();
    }
}