package controlStatements;

import java.util.Scanner;
public class CreditLimit{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int accountNumber = input.nextInt();

        System.out.print("Enter balance at the beginning of the month: ");
        int beginningBalance = input.nextInt();

        System.out.print("Total of all items purchased at the end of the month: ");
        int itemCharges = input.nextInt();

        System.out.print("Enter total of all credits applied this month: ");
        int creditTotal = input.nextInt();

        System.out.print("Allowed credit limit: ");
        int creditLimit = input.nextInt();

        int newBalance = (beginningBalance + itemCharges - creditTotal);
        System.out.println("The new balance is " + newBalance);

        if(newBalance > creditLimit){
            System.out.println("Credit limit exceeded");
        }

    }
}
