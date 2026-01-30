package mrChisAssignment;

import java.util.Scanner;
import java.util.Random;

public class RandomNumber{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int max = 10;
        int min = 1;

        int randomNumber = random.nextInt((max - min) + 1);
        
        int number = 0;
        

        while(number != randomNumber){
            System.out.print("Enter random number of choice:");  
            number = input.nextInt();

            if(number > randomNumber){
                System.out.println("Too high, try again");
            }

            if(number < randomNumber){
                System.out.println("Too low,try again");
            }

            if(number == randomNumber){
                System.out.println("Correct guess");    
            }


        }        

    }
}
