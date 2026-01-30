import java.util.Scanner;
public class Comparison{

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of choice: ");
        int number = input.nextInt();
        int square = number * number;
        System.out.println("The square of " + number + " is " + square);
        if(number > 100){
        System.out.printf("%d is greater than %d%n",number,100);
        }
        if(number == 100){
        System.out.printf("%d is equal to %d%n",number,100);
        }
        if(number < 100){
        System.out.printf("%d is less than %d%n",number,100);
        }
        if(square > 100){
        System.out.printf("%d is greater than %d%n",square,100);
        }
        if(square == 100){
        System.out.printf("%d is equal to %d%n",square,100);
        }
        if(square < 100){
        System.out.printf("%d is less than %d%n",square ,100);
        }
   }
}
