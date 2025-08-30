
import java.util.Scanner;

public class namePrime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        System.out.println("Hello " + name + ", you are " + age + " years old.");

        System.out.print("Enter a number: ");
        int num = input.nextInt();

        if (age > 21) {
            //Armstrong
            int originalNum = num;
            int result = 0;
            int digits = String.valueOf(num).length();

            while (num != 0) {
                int digit = num % 10;
                result += Math.pow(digit, digits);
                num /= 10;
            }

            if (result == originalNum) {
                System.out.println(originalNum + " is an Armstrong number.");
            } else {
                System.out.println(originalNum + " is NOT an Armstrong number.");
            }
        } else {
            //prime
            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false;
            } else {
                for (int i = 2; i <= Math.sqrt(num); i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime) {
                System.out.println(num + " is a prime number.");
            } else {
                System.out.println(num + " is NOT a prime number.");
            }
        }

        input.close();
    }
}
