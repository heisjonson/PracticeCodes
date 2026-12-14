import java.util.Scanner;

    public class Arithmetic{
        public static void main(String[] args){
        Scanner input = new Scanner(System.in);


        System.out.print("Enter first Number: ");
        int firstNumber = input.nextInt();

        System.out.print("Enter Second Number: ");
        int secondNumber = input.nextInt();


        int square1 = firstNumber * firstNumber;
        int square2 = secondNumber * secondNumber;

        int total = square1 - square2;

            System.out.printf("The Square of First Number is %d%n", square1);
            System.out.printf("The Square of Second Number is %d%n", square2);

        System.out.printf("The Square difference of both Numbers is %d%n", total);


        }

    }