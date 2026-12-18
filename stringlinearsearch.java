import java.util.Scanner;

public class stringlinearsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of strings: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] arr = new String[n];
        System.out.println("Enter " + n + " strings:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }

        System.out.print("Enter string to search: ");
        String target = sc.nextLine();

        int index = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i].equalsIgnoreCase(target)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Found at index: " + index);
        } else {
            System.out.println("String not found.");
        }
        sc.close();
    }
}