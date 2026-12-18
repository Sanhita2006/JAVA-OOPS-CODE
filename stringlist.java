import java.util.ArrayList;
import java.util.Scanner;

public class stringlist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        System.out.print("How many strings to add? ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter string " + (i + 1) + ": ");
            list.add(sc.nextLine());
        }

        System.out.println("String List: " + list);

        System.out.print("Enter string to remove: ");
        String toRemove = sc.nextLine();
        if (list.remove(toRemove)) {
            System.out.println("Updated List: " + list);
        } else {
            System.out.println("String not found in list.");
        }
        sc.close();
    }
}