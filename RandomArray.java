import java.security.SecureRandom;
import java.util.Arrays;
public class RandomArray{
    public static void main(String[] args){
        int [] randomArray = new int[10];
       SecureRandom randy = new SecureRandom(); 

        for (int index = 0; index < randomArray.length; index++){
            randomArray[index] = randy.nextInt(10)+1;
        }
         int[] frequency = new int [10];
        for (int roll = 0; roll < randomArray.length; roll++){
            frequency[randomArray[roll] -1 ]++;
        }
        System.out.println("Numbers: " + Arrays.toString(frequency));
            for(int index =0; index < randomArray.length; index++){
            System.out.printf("%d appeared %d time(s)%n", index + 1, frequency[index]); 

            }
    }
}