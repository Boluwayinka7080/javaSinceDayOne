package sinceDayOne;

import java.util.Scanner;
public class Geometry{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter three points ");
    double point = input.nextDouble();
    System.out.print("Enter side1 ");
    int side1 = input.nextInt();

    System.out.print("Enter x2 ");
    int side2 = input.nextInt();

    System.out.print("Enter side3 ");
    int side3 = input.nextInt();

    double s = (side1 + side2 + side3)/2;
   double area = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    
    System.out.print("The area is " + area);






}




}
