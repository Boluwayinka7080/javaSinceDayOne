package sinceDayOne;

import java.util.Scanner;
public class Feet{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter number of feet: ");
    double numberOfFeet = input.nextDouble();

    double foot = 0.305;
    double footInMetres = numberOfFeet * foot;
    System.out.println("The number of feet in metres is " + footInMetres);
 }
}
