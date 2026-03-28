public class ArrayQueue {
    private int[] arr;
    private int front, rear, size;

    public ArrayQueue(int capacity) {
        arr = new int[capacity];
        front = size = 0;
        rear = -1;
    }

    public void enqueue(int item) {
        if (size == arr.length) return;
        rear = (rear + 1) % arr.length;
        arr[rear] = item;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) return -1;
        int item = arr[front];
        front = (front + 1) % arr.length;
        size--;
        return item;
    }

    public int peek() {
        return isEmpty() ? -1 : arr[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}