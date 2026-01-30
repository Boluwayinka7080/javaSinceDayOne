package sinceDayOne;

import java.util.Scanner;
import java.util.Random;

public class High{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    Random random = new Random();

        int max = 15;
        int min = 0;
    
   int randomNumber = random.nextInt((max - min) - 1);
    int number = 0;
        while(number != randomNumber){
        System.out.print("Enter random number of choice: ");
         number = input.nextInt();
        
        if(number > randomNumber){
        System.out.print("Too high,try again");
        }
        if(number < randomNumber){
        System.out.print("Too low,try again");
        }
        if(number == randomNumber){
        System.out.print("Correct guess");
        }

}





}






}
