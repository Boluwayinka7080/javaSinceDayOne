package sinceDayOne;

import java.util.Scanner;
public class Acceleration{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter speed v in m/s ");
    int v = input.nextInt();

    System.out.print("Enter acceleration in m/s ");
    double a = input.nextDouble();

    double length = (v * v)/(2 * a);
    System.out.print("The length is " + length);
    





}






}
