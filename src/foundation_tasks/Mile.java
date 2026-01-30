package foundation_tasks;


import java.util.Scanner;
public class Mile{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter mile of trip");
        double consoleInMile = input.nextDouble();

         double mile = 1.6 * consoleInMile;
          System.out.print("consoleInMile is " +  mile);

    }
}
