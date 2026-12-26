import java.security.SecureRandom;
public class RandomNumbers{
    public static void main(String[] args){
       SecureRandom randy = new SecureRandom(); 
        int number = 1 + randy.nextInt(100);
        System.out.println(number);
    }
}