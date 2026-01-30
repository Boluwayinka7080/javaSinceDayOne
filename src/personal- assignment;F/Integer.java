import java.util.Scanner;
public class Integer{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of choice: ");
        int number = input.nextInt();

        if(number > -1){
        System.out.print(number + " is A positive number");
        }
        if(number < 0){
        System.out.print(number + " is a negative number");
        }
        if(number > -1 && number < 1){
        System.out.print(number + " is zero");
        } 

}
}
