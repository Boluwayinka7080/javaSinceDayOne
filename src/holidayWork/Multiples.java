import java.util.Scanner;
public class Multiples{

    public static void main(String[] args){

    Scanner input = new Scanner(System.in);
    System.out.println("Enter two numbers: ");
    int firstNumber = input.nextInt();
    System.out.println("The first number is " + firstNumber);

    int secondNumber = input.nextInt();
    System.out.println("The second number is " + secondNumber);
    int firstNumberTriple = firstNumber * 3;
    System.out.println(firstNumberTriple + " is the triple of " + firstNumber);
    int secondNumberDouble = secondNumber * 2;
    System.out.println(secondNumberDouble + " is the double of " + secondNumber );
    if(firstNumberTriple % secondNumberDouble == 0){           
    System.out.println(firstNumberTriple + " is a multiple of " + secondNumberDouble);
    }
    else{
    System.out.println(firstNumberTriple + " is not a multiple of " + secondNumberDouble);
}

    }
}
