class StackNode {
    int data;
    StackNode next;

    StackNode(int data) {
        this.data = data;
    }
}

public class LinkedStack {
    private StackNode top;
    private int size = 0;

    public void push(int item) {
        StackNode newNode = new StackNode(item);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public int pop() {
        if (isEmpty()) return -1;
        int value = top.data;
        top = top.next;
        size--;
        return value;
    }

    public int peek() {
        return isEmpty() ? -1 : top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}