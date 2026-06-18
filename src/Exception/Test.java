package Exception;

import java.io.IOException;
import java.util.Scanner;

//ArithmeticException
public class Test {
    public static void main(String[]args){

    Scanner sc= new Scanner(System.in);
    int balance = 5000;
    int correctpassword = 1234;
    try{
        System.out.println("Enter password");
        int pass = sc.nextInt();
        if(pass !=correctpassword){
           throw new RuntimeException("Wrong password") ;
        }
        System.out.println("Enter amount to withdraw: ");
        int amount = sc.nextInt();
        if(amount > balance){
            throw new RuntimeException("Insufficient balance");
        }
        balance = balance - amount;
        System.out.println("Transaction Successfull  ");
        System.out.println("withdraw Amount:"+amount);
        System.out.println("Remaining balance = "+balance);

    }catch (Exception e){
        System.out.println("Transaction Faild"+e.getMessage());
    }
    sc.close();

    }
}
