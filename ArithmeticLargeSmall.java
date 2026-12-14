import java.util.Scanner;

    public class ArithmeticLargeSmall{
        public static void main(String[] args){
        Scanner input = new Scanner(System.in);


        System.out.print("Enter First Number: ");
        int firstNumber = input.nextInt();

        System.out.print("Enter Second Number: ");
        int secondNumber = input.nextInt();

        System.out.print("Enter Third Number: ");
        int thirdNumber = input.nextInt();

    if (firstNumber > secondNumber && firstNumber > thirdNumber){
            System.out.printf("%d is the largest number%n", firstNumber);
        }
        else if (secondNumber > firstNumber && secondNumber > thirdNumber){
            System.out.printf("%d is the largest number%n", secondNumber);
        }
        else if (thirdNumber > firstNumber && thirdNumber > secondNumber){
            System.out.printf("%d is the largest number%n", thirdNumber);
        }
    if (firstNumber < secondNumber && firstNumber < thirdNumber){
            System.out.printf("%d is the smallest number%n", firstNumber);
        }
        else if (secondNumber < firstNumber && secondNumber < thirdNumber){
            System.out.printf("%d is the smallest number%n", secondNumber);
        }
        else if (thirdNumber < firstNumber && thirdNumber < secondNumber){
            System.out.printf("%d is the smallest number%n", thirdNumber);
        }
        int sum = 0;
        int average =0;
        int product =0;

        sum = firstNumber + secondNumber + thirdNumber;
        average = sum / 3;
        product = firstNumber * secondNumber * thirdNumber;

            System.out.printf("The Sum is %d%n", sum);
            System.out.printf("The Average is %d%n", average);
            System.out.printf("The Product is %d%n", product);

    }
       
}

    