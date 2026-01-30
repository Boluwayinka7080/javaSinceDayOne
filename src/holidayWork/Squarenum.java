import java.util.Scanner;
public class Squarenum{

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.print("Enter two numbers");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int squareOfNum1= num1 * num1;
        int squareOfNum2 = num2 * num2;

        System.out.println("The square of the first number is squareofNum1");
        System.out.println("The square of the second number is squareofNum2");
        System.out.println("The sum of their squares is squareofNum1 + squareofNum2");
        System.out.println("The difference of their squares is squareofNum1 - squareofNum2");
       }}
