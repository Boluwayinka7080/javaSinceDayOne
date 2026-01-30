package controlStatements;

import java.util.Scanner;
public class ValidateInput{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
        System.out.print("Enter any number of choice: ");
        int number = input.nextInt();

        while(number != 1 &&  number != 2){
            System.out.print("Enter another number: ");
            number = input.nextInt();
        }

        System.out.print("Correct,your number is valid!");

    }



}
