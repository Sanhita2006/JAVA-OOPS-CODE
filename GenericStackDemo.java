import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.Scanner;

class GenericStack<T> {
    private ArrayList<T> items = new ArrayList<>();

    public void push(T item) {
        items.add(item);
    }

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return items.remove(items.size() - 1);
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    @Override
    public String toString() {
        return items.toString();
    }
}

public class GenericStackDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GenericStack<Integer> stack = new GenericStack<>();

        System.out.print("How many integers to push? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            stack.push(sc.nextInt());
        }

        System.out.println("Stack: " + stack);
        if (!stack.isEmpty()) {
            System.out.println("Top element: " + stack.peek());
            System.out.println("Popped: " + stack.pop());
            System.out.println("Stack after pop: " + stack);
        }
        sc.close();
    }
}