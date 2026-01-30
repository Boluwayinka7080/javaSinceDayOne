import java.util.Scanner;
public class IntegerComparism{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter integer of choice: ");
    int number = input.nextInt();

    int numberSquare = number * number;
    
    if(number > 100){
    System.out.println("The number is greater than 100");
    }else if(number < 100){
    System.out.println("The number  is less than 100");
    }else{
    System.out.println("Number is equal to 100");
    }

    if(numberSquare > 100){
    System.out.println("The number square" + numberSquare + " is greater than 100");
    }else if(numberSquare < 100){
    System.out.println("The number sqaure" + numberSquare + " is less than 100");
    }else{
    System.out.println("Number square" + numberSquare + " is equal to 100");
    }


}
 

    }
