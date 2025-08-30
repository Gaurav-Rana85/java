import java.util.Scanner;

public class rana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        if (str.length() < 4) {
            System.out.println("String too short!");
            return;
        }
        char ch = str.charAt(1);
        if ((ch == 'a' || ch == 'c' || ch == 'w' || ch == 'm') && str.length() > 4) {
            System.out.println("Quadratic Equation:");
            System.out.print("Enter a: ");
            double a = sc.nextDouble();
            System.out.print("Enter b: ");
            double b = sc.nextDouble();
            System.out.print("Enter c: ");
            double c = sc.nextDouble();
            double d = b * b - 4 * a * c;
            if (d > 0) {
                System.out.println("Root1: " + ((-b + Math.sqrt(d)) / (2 * a)));
                System.out.println("Root2: " + ((-b - Math.sqrt(d)) / (2 * a)));
            } else if (d == 0) {
                System.out.println("Root: " + (-b / (2 * a)));
            } else {
                System.out.println("Complex roots");
            }
        }
        else if (ch == 'e' || ch == 'q' || ch == 'z') {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            if (isPrime(num)) {
                System.out.println(num + " is prime. Printing first 50 odd numbers:");
                int count = 0, odd = 1;
                do {
                    System.out.print(odd + " ");
                    odd += 2;
                    count++;
                } while (count < 50);
            } else {
                System.out.println(num + " is not prime.");
            }
        }
        else {
            System.out.println("Your name: Gaurav Rana");
        }
        sc.close();
    }
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
