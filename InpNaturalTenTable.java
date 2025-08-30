
import java.util.Scanner;
public class InpNaturalTenTable {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        int sum = 0;
        if((num % 2 )== 0){
            for(int i =1; i <= 1000; i++){
                sum=sum+i;
            }
        }
       System.out.println("The sum of first 1000 natural numbers is: " + sum);
        input.close();
        if(num % 2 != 0){
            for(int i = 1; i <= 50; i++){
                System.out.println("10 x " + i + " = " + (10 * i));
            }
        }
    }
}
