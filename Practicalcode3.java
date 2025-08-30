import java.util.*;

public class Practicalcode3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int TOTAL_CUSTOMERS = 5;
        final int LIMIT_ITEMS = 10;

        String[][] purchasedItems = new String[TOTAL_CUSTOMERS][];

        for (int c = 0; c < TOTAL_CUSTOMERS; c++) {
            System.out.print("How many items did Customer " + (c + 1) + " buy (1-10)? ");
            int count = sc.nextInt();
            while (count < 1 || count > LIMIT_ITEMS) {
                System.out.print("Invalid number! Try again (1-10): ");
                count = sc.nextInt();
            }

            purchasedItems[c] = new String[count];
            for (int k = 0; k < count; k++) {
                System.out.print("Enter item " + (k + 1) + " for Customer " + (c + 1) + ": ");
                purchasedItems[c][k] = sc.next();
            }
        }

        System.out.println("\n--- Initial Customer Purchase Summary ---");
        showSummary(purchasedItems, TOTAL_CUSTOMERS, LIMIT_ITEMS);

        boolean active = true;
        while (active) {
            System.out.println("\nMenu:");
            System.out.println("1. Rearrange items of a customer (split & rotate)");
            System.out.println("2. Exchange two customers' records");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("\nPick customer number (1-" + TOTAL_CUSTOMERS + "): ");
                    int custId = sc.nextInt();
                    while (custId < 1 || custId > TOTAL_CUSTOMERS) {
                        System.out.print("Invalid! Enter again (1-" + TOTAL_CUSTOMERS + "): ");
                        custId = sc.nextInt();
                    }
                    int index = custId - 1;
                    int total = purchasedItems[index].length;

                    System.out.print("Enter split point (1-" + total + "): ");
                    int pos = sc.nextInt();
                    while (pos < 1 || pos > total) {
                        System.out.print("Invalid! Enter again (1-" + total + "): ");
                        pos = sc.nextInt();
                    }
                    int splitIdx = pos - 1;

                    String[] list = purchasedItems[index];
                    int size = list.length;
                    for (int t = 0; t < splitIdx; t++) {
                        String first = list[0];
                        for (int m = 0; m < size - 1; m++) {
                            list[m] = list[m + 1];
                        }
                        list[size - 1] = first;
                    }

                    System.out.println("\n--- Updated Summary After Rearrangement ---");
                    showSummary(purchasedItems, TOTAL_CUSTOMERS, LIMIT_ITEMS);
                    break;

                case 2:
                    System.out.print("\nEnter two customer numbers to exchange (e.g., 1 4): ");
                    int one = sc.nextInt();
                    int two = sc.nextInt();
                    while (one < 1 || one > TOTAL_CUSTOMERS || two < 1 || two > TOTAL_CUSTOMERS || one == two) {
                        System.out.print("Invalid! Enter two different numbers (1-" + TOTAL_CUSTOMERS + "): ");
                        one = sc.nextInt();
                        two = sc.nextInt();
                    }

                    String[] swap = purchasedItems[one - 1];
                    purchasedItems[one - 1] = purchasedItems[two - 1];
                    purchasedItems[two - 1] = swap;

                    System.out.println("\n--- Updated Summary After Swap ---");
                    showSummary(purchasedItems, TOTAL_CUSTOMERS, LIMIT_ITEMS);
                    break;

                case 3:
                    active = false;
                    System.out.println("Closing program...");
                    break;

                default:
                    System.out.println("Wrong choice! Please type 1, 2, or 3.");
            }
        }

        sc.close();
    }

    private static void showSummary(String[][] data, int customers, int maxItems) {
        System.out.printf("%-10s", "Customer");
        for (int i = 0; i < maxItems; i++) {
            System.out.printf("%10s", "I" + (i + 1));
        }
        System.out.println();

        for (int c = 0; c < customers; c++) {
            System.out.printf("%-10s", "Cust" + (c + 1));
            for (int j = 0; j < maxItems; j++) {
                if (j < data[c].length) {
                    System.out.printf("%10s", data[c][j]);
                } else {
                    System.out.printf("%10s", "-");
                }
            }
            System.out.println();
        }
    }
}
