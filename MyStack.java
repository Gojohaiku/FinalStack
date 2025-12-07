
import java.util.Scanner;

public class MyStack {

    private int[] stack;
    private int top;

    public MyStack(int size) {
        stack = new int[size];
        top = -1;
    }

    public void push(int value) {
        if (top == stack.length - 1) {
            System.out.println("Stack is full!");
        } else {
            stack[++top] = value;
            displayStack();
        }
    }

    public int pop() {
        if (top == -1) {
            System.out.println("Stack is empty!");
            return -1;
        } else {
            int poppedValue = stack[top--];
            displayStack();
            return poppedValue;
        }
    }

    public int peek() {
        if (top == -1) {
            System.out.println("Stack is empty!");
            return -1;
        } else {
            System.out.println("Top element: " + stack[top]);
            return stack[top];
        }
    }

    public void displayStack() {
        if (top == -1) {
            System.out.println("Stack is empty!");
            return;
        }

        System.out.println("Current Stack: ");
        for (int i = top; i >= 0; i--) {
            System.out.printf("| %d |\n", stack[i]);
            System.out.println(" ---- ");
        }
    }

    public static int getIntInput(Scanner sc) {
        while (!sc.hasNextInt()) {
            String invalidInput = sc.next();
            System.out.println("'" + invalidInput + "' is not a valid integer.\n Please enter a valid number.");
        }
        return sc.nextInt();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stack size: ");
        int size = getIntInput(sc);
        MyStack stack = new MyStack(size);

        while (true) {
            System.out.println("\nPlease choose an action:");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            int choice = getIntInput(sc);

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int value = getIntInput(sc);
                    stack.push(value);
                    break;

                case 2:
                    int poppedValue = stack.pop();
                    if (poppedValue != -1) {
                        System.out.println("Popped: " + poppedValue);
                    }
                    break;

                case 3:
                    stack.peek();
                    break;

                case 4:
                    stack.displayStack();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
