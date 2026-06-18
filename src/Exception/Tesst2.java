package Exception;

import java.io.IOException;
import java.util.Scanner;

public class Tesst2 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int balance = 6000;
        int currentpassword = 1234;
        System.out.println("Enter your password");
        try{
          int  pass = sc.nextInt();
            if(pass != currentpassword){
                throw new RuntimeException("Sorry you are type the wrong  password");
            }
            System.out.println("Enter Amount to withdraw");
            int amount = sc.nextInt();
            if(amount >balance){
                throw new RuntimeException("Ensufficent balance ");

            }
            balance = amount - balance;
            System.out.println("Transaction successfull ");
            System.out.println("Withdraw amount:"+amount);
            System.out.println("Remaininig balance is: "+ balance);
        }catch (Exception e){
            System.out.println("your transaction is faild"+e.getMessage());
        }
        sc.close();
    }
}
