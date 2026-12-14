import java.util.Scanner;

    public class ComparingIntegers{
        public static void main(String[] args){
        Scanner input = new Scanner(System.in);


        System.out.print("Enter Number: ");
        int number = input.nextInt();
        
        int square = number * number;
        int givenValue =100;

            System.out.printf("The Square is %d%n", square);
        
         if (square == givenValue){
            System.out.printf("%d == %d%n", square, givenValue);
         }
          if (square != givenValue){
            System.out.printf("%d != %d%n", square, givenValue);
         }
          if (square < givenValue){
            System.out.printf("%d < %d%n", square, givenValue);
         }
          if (square > givenValue){
            System.out.printf("%d > %d%n", square, givenValue);
         }
          if (square <= givenValue){
            System.out.printf("%d <= %d%n", square, givenValue);
         }
         if (square >= givenValue){
            System.out.printf("%d >= %d%n", square, givenValue);
         }


        }

    }