import java.util.Scanner;
public class ThreeDivisible{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter any number" );
        int number = input.nextInt();

    if(number % 3 == 0){
    System.out.print(number + " is a divisible of 3");
    }else
    System.out.print(number + " is  not a divisible of 3");
}
    }
