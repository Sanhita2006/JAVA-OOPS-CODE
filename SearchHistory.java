class Stack {
    private String[] items;
    private int top;
    private int capacity;

    public Stack(int capacity) {
        this.capacity = capacity;
        this.items = new String[capacity];
        this.top = -1;
    }

    public void push(String query) {
        if (top == capacity - 1) {
            System.out.println("Search history is full.");
            return;
        }
        items[++top] = query;
    }

    public String pop() {
        if (isEmpty()) {
            System.out.println("Search history is empty.");
            return null;
        }
        return items[top--];
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return items[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("No search history.");
            return;
        }
        System.out.println("Search History (most recent first):");
        for (int i = top; i >= 0; i--) {
            System.out.println("- " + items[i]);
        }
    }
}

public class SearchHistory {
    public static void main(String[] args) {
        Stack history = new Stack(5);
        history.push("Java OOP");
        history.push("Custom Exceptions in Java");
        history.push("GitHub push commands");

        history.display();
        System.out.println("Last removed: " + history.pop());
        System.out.println("Current top: " + history.peek());
    }
}