import java.util.Scanner;
public class BaseFive{
    public static void main(String[] args){
    int number = 20;
    System.out.print(baseTwoConversion(number));

}
    
    public static String baseTwoConversion(int number){
    String remainder = "";
    while(number != 0){
    remainder = (number % 2 + "" + remainder);
    number = number/2;
        }
        return remainder;
        }



    public static int baseTwoToFive(){
    baseTwoConversion(number);
//    String number = binary + "";
    int calculate = 0;
    for(int count = 0 ; count < remainder.length() ; count++){
    calculate += (remainder % 10) * Math.pow(5,count);
    remainder/= 10;
    } 
        return calculate;
        }


}
