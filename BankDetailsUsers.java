    public class BankDetailsUsers{
        public static void main(String[] args) {
            BankDetails account1 = new BankDetails("John Doe", 123456789, 1000, 1234, 30, "john.doe@email.com");
            BankDetails account2 = new BankDetails("Jane Smith", 987654321, 5000, 5678, 25, "jane.smith@email.com");
            BankDetails account3 = new BankDetails("Johnson John", 1564324687, 9000, 4653, 18, "johnson.john@email.com");
            BankDetails account4 = new BankDetails("Basit Alao", 543215423, 7000, 4321, 25, "basit.alao@email.com");
             System.out.println();

            account1.introduce();
            if (account1.pinValidation(1444)){
                account1.deposit(1500);
                account1.withdraw(200);
                account1.transfer(300, account2);
            }
            
            account2.introduce();
            if (account2.pinValidation(5678)){
                account2.deposit(2000);
                account2.withdraw(1000);
                account2.transfer(5000, account1);
            } 
            
            account3.introduce();
            if (account3.pinValidation( 4653)){
                account3.deposit(2000);
                account3.withdraw(1000);
                account3.transfer( 100, account4);
            }
            
            account4.introduce();
            if (account4.pinValidation(4321)){
                account4.deposit(2000);
                account4.withdraw(1000);
                account4.transfer(5000, account3);
            }  

            System.out.println();
        }   


    }

