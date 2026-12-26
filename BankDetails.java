import java.util.Scanner;
public class BankDetails{
    
    
        private String name;
        private int accountNumber;
        private int balance;
        private int pin;
        private int age;
        private String email;


        public BankDetails(String name, int accountNumber, int balance, int pin, int age, String email) {
            
            this.name = name;
            this.accountNumber = accountNumber;
            this.balance = balance;
            this.pin = pin;
            this.age = age;
            this.email = email;

        }
        public void introduce(){
            System.out.println("=============$JayDBank🏦=================");
            System.out.println("Name: " + name);
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Balance: " + balance);
            System.out.println("Age: " + age);
            System.out.println("Email: " + email);
        }
        public boolean pinValidation(int enteredPin){
                if(enteredPin != this.pin){
                   System.out.println("Incorrect PIN. Please enter the correct PIN.");
                   return false;
                }else{
                    System.out.println("PIN accepted.");
                    return true;
                }
        }
            
        public void deposit(int amount){
            if (amount > 0){
            balance += amount;
            System.out.println("<<<<<<<<<<Update>>>>>>>>>>");
            System.out.println("Deposited: " + amount);
            System.out.println("New Balance: " + balance);
            }
            else{
                System.out.print("Invalid deposit amount. Please enter a positive amount.");
            }
        }
        public void withdraw(int amount){
            if (amount < 0){
                System.out.print("Invalid withdrawal amount. Please enter a positive amount.");
            }
            else if(amount <= balance){
                balance -= amount;
                System.out.println("Withdrawn: " + amount);
                System.out.println("New Balance: " + balance);
            }else{
                System.out.println("Insufficient Balance");
            }
            
        }
        public int transfer(int amount, BankDetails recipient){

                if(amount <= 0){
                    System.out.println("Invalid transfer amount. Please enter a positive amount.");
                }
                else if(amount <= balance){
                    balance -= amount;
                    recipient.balance += amount;
                    System.out.println("Transferred: " + amount + " to " + recipient.name);
                    System.out.println("New Balance: " + balance);

                }else{
                    System.out.println("Insufficient Balance");
                   
                }
                 return balance;
            }
}