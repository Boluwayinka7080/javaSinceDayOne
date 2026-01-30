import java.util.Scanner;
public class BmiCalculations{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter your weight in kilograms : ");
    double weight = input.nextInt();

    System.out.print("Enter your height in inches: ");
    double height = input.nextInt();

    double bodyMassIndex = weight / (height * height);
    System.out.print("Your body mass is " + bodyMassIndex);

    if(bodyMassIndex < 18.5){
    System.out.print("Underweight");
    }

    if(bodyMassIndex > 18.49 && bodyMassIndex < 25.0){
    System.out.print("Healthy");
    }

    if(bodyMassIndex > 24.9 && bodyMassIndex < 30.0){
    System.out.print("Overweight");    
    }

    if(bodyMassIndex > 29.9){
    System.out.print("Obesity");
    }





     }
}
