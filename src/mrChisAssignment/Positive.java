package mrChisAssignment;

import java.util.Scanner;
    public class Positive{
        public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int integer = input.nextInt();
    if(integer % 2 != 0){
    System.out.print(integer + " is a prime number");
    }
    else{
    System.out.print(integer + " is an even number");
    }
    


}

}

