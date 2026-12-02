public class Stack {
    int size;
    int top;
    int[] stack;

    Stack(int size) {
        this.size = size;
        this.top = -1;
        stack = new int[size]; // array created
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == size - 1;
    }

    void push(int value) {
        if (isFull()) {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        stack[top] = value;

        System.out.println(value + " inserted into Stack");

    }

    int pop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        int value = stack[top];
        top--;
        return value;
    }

    int stackTop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return stack[top];
    }

    int peek(int position) {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        int index = top - position + 1;
        if (index < 0 || index > top) {
            System.out.println("Invalid Position");
            return -1;
        }
        return stack[index];
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return;
        }

        System.out.println("Stack Elements");

        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }

}