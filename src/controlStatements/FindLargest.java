package controlStatements;

import java.util.Scanner;
public class FindLargest{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

        System.out.print("Enter ten different numbers of choice: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();
        int number4 = input.nextInt();
        int number5 = input.nextInt();
        int number6 = input.nextInt();
        int number7 = input.nextInt();
        int number8 = input.nextInt();
        int number9 = input.nextInt();
        int number10 = input.nextInt();

        int largest = 0;


        number1 = largest;
        if(number2 > largest){
            largest = number2;
        }
        if(number3 > largest){
            largest = number3;
        }
        if(number4 > largest){
            largest = number4;
        }
        if(number5 > largest){
            largest = number5;
        }
        if(number6 > largest){
            largest = number6;
        }
        if(number7 > largest){
            largest = number7;
        }
        if(number8 > largest){
            largest = number8;
        }
        if(number9 > largest){
            largest = number9;
        }
        if(number10 > largest){
            largest = number10;
        }

        System.out.print("The largest number is " + largest);

    }

}
