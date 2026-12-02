
public class MainStackLL {
    public static void main(String[] args) {

        StackLL stack = new StackLL();

        // Push elements
        stack.push(40);
        stack.push(30);
        stack.push(20);
        stack.push(10);

        // Display stack
        System.out.println("\nStack Elements:");
        stack.display();

        // Peek top element
        System.out.println("\nTop Element: " + stack.peek());

        // Peek element at a specific position
        System.out.println("Element at position 2: " + stack.peekPos(2));
        System.out.println("Element at position 4: " + stack.peekPos(4));

        // Pop element
        System.out.println("\nPopped Element: " + stack.pop());

        // Display after pop
        System.out.println("\nStack After Pop:");
        stack.display();

        // Check if stack is empty
        System.out.println("\nIs Stack Empty? " + stack.isEmpty());

        // Pop remaining elements
        System.out.println("\nPopping remaining elements:");
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        // Check empty stack
        System.out.println("\nIs Stack Empty? " + stack.isEmpty());

        // Test pop on empty stack
        stack.pop();

        // Test peek on empty stack
        stack.peek();
    }
}
