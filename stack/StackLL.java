public class StackLL {
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public Node() {
        top = null;
    }

    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        System.out.println(value + " Pushed");
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        int value = top.data;
        top = top.next;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;
    }

    // Positions start at 1, with the top element at position 1.
    public int peekPos(int position) {
        if (position <= 0) {
            System.out.println("Position is Invalid");
            return -1;
        }

        Node temp = top;
        int count = 1;
        while (temp != null && count < position) {
            temp = temp.next;
            count++;
        }

        if (temp == null) {
            System.out.println("Position does not exist");
            return -1;
        }
        return temp.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Top");
        Node temp = top;
        while (temp != null) {
            System.out.println(temp.data);
            System.out.println("--------");
            temp = temp.next;
        }
    }
}
