package foundation_tasks;

import java.util.Scanner;
public class Circle{
     public static void main(String[] args){
        Scanner input = new Scanner(System.in);


        int radius = input.nextInt();
        float diameter = 2 * radius;
        float circumferenece = (float) (2 * Math.PI);
        float area = input.nextFloat();

        System.out.print("The radius of the circle is " + radius);
        diameter = 2 * radius;

        System.out.print("The diameter of the circle is " + diameter);
//        Math.PI = 3.14159;
        float circumference = (float) (2 * Math.PI);

        System.out.print("The circumference is " + circumference);
        area = input.nextFloat();

        System.out.print("The area of the circle is " + area);

        
     



   }


}
