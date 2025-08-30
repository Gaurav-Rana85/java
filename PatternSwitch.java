import java.util.Scanner;

public class PatternSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose a pattern:");
            System.out.println("1. Diamond Star");
            System.out.println("2. Even Numbers");
            System.out.println("3. Odd Pyramid");
            System.out.println("4. Number Triangle");
            System.out.println("5. Reverse Odd");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            if (choice == 0) break;

            System.out.print("Enter number of rows: ");
            int rows = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= rows - i; j++) System.out.print(" ");
                        for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
                        System.out.println();
                    }
                    for (int i = rows - 1; i >= 1; i--) {
                        for (int j = 1; j <= rows - i; j++) System.out.print(" ");
                        for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
                        System.out.println();
                    }
                    break;

                case 2:
                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= i; j++) System.out.print(j * 2);
                        System.out.println();
                    }
                    break;

                case 3:
                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= rows - i; j++) System.out.print(" ");
                        for (int j = 1; j <= 2 * i - 1; j++)
                            System.out.print((j % 2 == 0 ? i : (2 * j - 1)) + " ");
                        System.out.println();
                    }
                    break;

                case 4:
                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= i; j++) System.out.print(j);
                        System.out.println();
                    }
                    break;

                case 5:
                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= rows - i; j++) System.out.print(" ");
                        for (int j = 2 * i - 1; j >= 1; j -= 2) System.out.print(j);
                        System.out.println();
                    }
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
        sc.close();
        System.out.println("Exited. Goodbye!");
    }
}
