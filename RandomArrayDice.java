import java.security.SecureRandom;
import java.util.Arrays;
public class RandomArrayDice{
    public static void main(String[] args){
       SecureRandom randy = new SecureRandom(); 

         int[] frequency = new int [13];
        for (int roll = 0; roll < 36_000_000; roll++){
            int firstDice = randy.nextInt(6)+1;
            int secondDice = randy.nextInt(6)+1;
            int sum = firstDice + secondDice;
            frequency[sum]++;
        }
        System.out.println("Numbers: " + Arrays.toString(frequency));
            for(int index =2; index < frequency.length; index++){
            System.out.printf("%6d Appeared %12d times %n", index, frequency[index]); 

            }
    }
}