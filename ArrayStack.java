public class ArrayStack {
    private int[] arr;
    private int top;

    public ArrayStack(int size) {
        arr = new int[size];
        top = -1;
    }

    public void push(int item) {
        if (top == arr.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top] = item;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return arr[top--];
    }

    public int peek() {
        return isEmpty() ? -1 : arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }
}