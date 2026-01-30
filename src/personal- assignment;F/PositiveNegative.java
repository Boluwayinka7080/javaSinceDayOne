import java.util.Scanner;
public class PositiveNegative{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter any number of choice: ");
    int number = input.nextInt();
    if (number > 0){
    System.out.println(number + " is  a positive number");
    }
    if(number < 0){
    System.out.println(number + " is not a positive number");
    }


}

}
