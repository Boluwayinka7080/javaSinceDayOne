import java.util.Scanner;
public class Seperation{
    public static void main(String[] args){
    
        Scanner input = new Scanner(System.in);
        System.out.println("Enter five digits number" );
        int number = input.nextInt();

        int numb1 = number/ 10000;
        int numb2 = number/10000 % 10;
        int numb3 = number/1000 % 10;
        int numb4 = number/ 100 % 10;
        int numb5 = number % 10;


        System.out.printf("%d   %d   %d   %d   %d%n",numb1,numb2,numb3,numb4,numb5);
}}
