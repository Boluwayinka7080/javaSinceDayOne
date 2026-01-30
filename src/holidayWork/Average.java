import java.util.Scanner;
public class Average{

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Enter three numbers");

        int figure1 = input.nextInt();
        System.out.println("The first number is " + figure1);
        int figure2 = input.nextInt();
        System.out.println("The second number is " + figure2);
        int figure3 = input.nextInt();
        System.out.println("The third number is " + figure3);
        int sum = figure1 + figure2 + figure3;
        System.out.println("The sum is " + sum);
        int average = (figure1 + figure2 + figure3)/3;
        System.out.println("The average is " + average);
        int product = figure1 * figure2 * figure3;
        System.out.println("The product is " + product);

        if(figure1 > figure2 && figure1 > figure3){
        System.out.println("The larger number is " + figure1);
        }
        if(figure2 > figure1 && figure2 > figure3){
        System.out.println("The larger number is " + figure2);
        }

        if(figure3 > figure1 && figure3 > figure2){
        System.out.println("The larger number is " + figure3);
        }
    
            }
       }
