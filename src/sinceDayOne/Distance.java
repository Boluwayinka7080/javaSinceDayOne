package sinceDayOne;

import java.util.Scanner;
public class Distance{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter distance: ");
    double distance = input.nextDouble();

    System.out.print("Enter miles: ");
    double miles = input.nextDouble();

    System.out.print("Enter price: ");
    double price = input.nextDouble();

    double costOfDriving = (distance / miles) * price;
    System.out.print("The cost of driving is " + costOfDriving);







}
}
