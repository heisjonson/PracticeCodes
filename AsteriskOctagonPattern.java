public class AsteriskOctagonPattern {
    public static void main(String[] args) {
        int rows = 11; 
        
           
        
        for (int index  = 4; index <= rows; index+=2){
           
            for (int space = rows; space > index; space--){
                System.out.print(" ");
            }
        
           
            for (int star = 0; star <= index; star++){
                System.out.print(" X");
            }
            System.out.println();
        }




        for (int index =0; index <=4; index++){

            for (int space = rows; space > 10; space--) {
                System.out.print(" ");
            }

            for (int star = 0; star <= 10; star++) {
                System.out.print(" X");
            }
                
            System.out.println();
            }
            
            




        for (int index  = 8; index >= 4; index-=2){
           
            for (int space = rows; space > index; space--){
                System.out.print(" ");
            }
        
           
            for (int star = 0; star <= index; star++){
                System.out.print(" X");
            }
            System.out.println();
        }
           
        
          
    }
    
}