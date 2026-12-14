import java.util.Scanner;
public class Testing{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
       System.out.print("Enter a number: ");
         int number = input.nextInt();
       int sum = 0;
       int value = 60_000_000;
    //    sum = value + number;
       System.out.printf("Sum is: %,d%n", (value + number));

    }
}