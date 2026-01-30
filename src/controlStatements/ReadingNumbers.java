package controlStatements;

import java.util.Scanner;
public class ReadingNumbers{
    public static void main(String[] args){

    Scanner input = new Scanner(System.in);
        System.out.print("Enter any number of choice: ");
    //    int number = input.nextInt();
        String number = input.nextLine();

        int count = 0;
        int sum = 0;

        for(count = 0; count <= number.length() ; count++){
            sum += count;
            System.out.print(sum);
        }


    }

}
