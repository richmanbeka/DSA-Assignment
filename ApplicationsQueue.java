import java.util.LinkedList;
import java.util.Queue;

public class ApplicationsQueue {

    public static void printerQueue() {
        Queue<String> queue = new LinkedList<>();

        queue.add("Job1");
        queue.add("Job2");
        queue.add("Job3");

        while (!queue.isEmpty()) {
            System.out.println("Printing: " + queue.poll());
        }
    }
}