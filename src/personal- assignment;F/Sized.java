import java.util.Scanner;
public class Sized{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter three numbers of choice: ");
        int firstNumber = input.nextInt();
        int secondNumber = input.nextInt();
        int thirdNumber = input.nextInt();
        int largest = 0;
        
        if(firstNumber > largest){
        largest = firstNumber;
        }
        
        if(secondNumber > firstNumber){
        largest = secondNumber;

        }
        if(thirdNumber > secondNumber){
        largest = thirdNumber;

        }  
        System.out.print("Largest number is " + largest);
}
}
        

