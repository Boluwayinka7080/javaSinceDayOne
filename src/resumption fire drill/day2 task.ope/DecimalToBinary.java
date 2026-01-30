import java.util.Scanner;
    public class DecimalToBinary{
    public static void main(String[] args){
    int number = 5;
    System.out.print(decimalToTwo(number));
}
public static String decimalToTwo(int number){
    if(number < 0){
    number *= -1;
    }
    String remainder = "";
    while(number != 0){
    remainder = (number % 2 + "" + remainder);
    number = number/2;
        }
        return remainder;
    }

}
