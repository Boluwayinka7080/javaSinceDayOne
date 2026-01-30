import java.util.Scanner;
public class Determine{
    public static void main(String[] args){
    Scanner input = new Scanner (System.in);
    System.out.println("Enter any number of choice: ");
    int number = input.nextInt();
    
    if(number % 2 == 0){
    System.out.print(number + " is an even number");
    }
    else{
    System.out.print(number + " is an odd number");
    }

}




}
